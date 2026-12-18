#!/usr/bin/env python3
"""Password Manager CLI - store credentials with hashed master password.

Note: This is a learning project. Stored passwords are obfuscated with a
key derived from the master password (XOR + base64), NOT production-grade
encryption. Never use it for real secrets.
"""
import argparse, base64, getpass, hashlib, hmac, json, os, secrets, string, sys
from pathlib import Path

VAULT = Path(__file__).with_name("vault.json")

def derive_key(master: str, salt: bytes) -> bytes:
    return hashlib.pbkdf2_hmac("sha256", master.encode(), salt, 120_000)

def xor_crypt(data: bytes, key: bytes) -> bytes:
    return bytes(b ^ key[i % len(key)] for i, b in enumerate(data))

def create_vault(master: str, path: Path = VAULT) -> dict:
    salt = secrets.token_bytes(16)
    vault = {"salt": base64.b64encode(salt).decode(),
             "verifier": hashlib.sha256(derive_key(master, salt)).hexdigest(),
             "entries": {}}
    save(vault, path); return vault

def save(vault: dict, path: Path = VAULT) -> None:
    path.write_text(json.dumps(vault, indent=2))

def unlock(master: str, path: Path = VAULT) -> tuple[dict, bytes]:
    vault = json.loads(path.read_text())
    key = derive_key(master, base64.b64decode(vault["salt"]))
    if not hmac.compare_digest(hashlib.sha256(key).hexdigest(), vault["verifier"]):
        raise ValueError("Wrong master password")
    return vault, key

def add_entry(vault, key, site, username, password):
    vault["entries"][site] = {
        "username": username,
        "password": base64.b64encode(xor_crypt(password.encode(), key)).decode()}

def get_entry(vault, key, site):
    e = vault["entries"][site]
    return e["username"], xor_crypt(base64.b64decode(e["password"]), key).decode()

def generate_password(length=16):
    alphabet = string.ascii_letters + string.digits + "!@#$%^&*"
    return "".join(secrets.choice(alphabet) for _ in range(length))

def strength(password: str) -> str:
    score = sum([len(password) >= 12, any(c.isupper() for c in password),
                 any(c.islower() for c in password), any(c.isdigit() for c in password),
                 any(c in string.punctuation for c in password)])
    return ["very weak", "weak", "fair", "good", "strong", "excellent"][score]

def demo():
    tmp = Path(__file__).with_name("demo_vault.json")
    vault = create_vault("demo-master", tmp)
    _, key = unlock("demo-master", tmp)
    add_entry(vault, key, "github.com", "rahul", "s3cret!Pass")
    add_entry(vault, key, "college-portal", "rahul.cse", generate_password())
    save(vault, tmp)
    vault, key = unlock("demo-master", tmp)
    print("Vault unlocked. Entries:", ", ".join(sorted(vault["entries"])))
    user, pw = get_entry(vault, key, "github.com")
    print(f"github.com -> user={user} password={pw} (strength: {strength(pw)})")
    print("Generated password:", generate_password(20))
    tmp.unlink()
    print("Demo vault cleaned up.")

def interactive():
    if not VAULT.exists():
        print("Creating new vault."); create_vault(getpass.getpass("Set master password: "))
    try:
        vault, key = unlock(getpass.getpass("Master password: "))
    except ValueError as e:
        print(e); return
    while True:
        cmd = input("\n[add/list/get/gen/quit] > ").strip().lower()
        if cmd == "quit": break
        elif cmd == "add":
            site, user = input("Site: "), input("Username: ")
            pw = input("Password (blank = generate): ") or generate_password()
            add_entry(vault, key, site, user, pw); save(vault); print("Saved.")
        elif cmd == "list": print("\n".join(sorted(vault["entries"])) or "(empty)")
        elif cmd == "get":
            site = input("Site: ")
            print(get_entry(vault, key, site) if site in vault["entries"] else "Not found.")
        elif cmd == "gen": print(generate_password(int(input("Length: ") or 16)))

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--demo", action="store_true", help="run non-interactive demo")
    args = ap.parse_args()
    demo() if args.demo else interactive()
