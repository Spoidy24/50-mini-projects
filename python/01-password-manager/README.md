# 01 · Password Manager CLI

A command-line password vault protected by a master password.

## Features
- Master password verified via PBKDF2-HMAC-SHA256 (`hashlib.pbkdf2_hmac`, 120k iterations) with a random salt — the master password itself is never stored
- Add / list / retrieve entries, persisted to `vault.json`
- Cryptographically secure password generator (`secrets` module)
- Password-strength checker

> ⚠️ Learning project: entries are XOR-obfuscated with a key derived from the master password, which is **not** production-grade encryption. Don't store real secrets.

## Run
```bash
python3 password_manager.py --demo   # non-interactive demo
python3 password_manager.py          # interactive CLI
```

## Concepts used
Hashing & key derivation, salts, `hmac.compare_digest`, JSON storage, base64, `argparse`, `getpass`.
