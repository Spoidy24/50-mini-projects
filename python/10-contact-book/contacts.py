#!/usr/bin/env python3
"""Contact Book - CRUD contacts with search, stored in JSON."""
import argparse, json, re
from dataclasses import asdict, dataclass
from pathlib import Path

STORE = Path(__file__).with_name("contacts.json")

@dataclass
class Contact:
    name: str
    phone: str
    email: str = ""
    city: str = ""

    def __str__(self):
        bits = [self.name, self.phone] + [b for b in (self.email, self.city) if b]
        return " | ".join(bits)

class ContactBook:
    def __init__(self, path=STORE):
        self.path = Path(path)
        data = json.loads(self.path.read_text()) if self.path.exists() else []
        self.contacts = [Contact(**c) for c in data]

    def save(self):
        self.path.write_text(json.dumps([asdict(c) for c in self.contacts], indent=2))

    def add(self, contact: Contact):
        if not re.fullmatch(r"\+?[\d\s-]{7,15}", contact.phone):
            raise ValueError(f"Invalid phone number: {contact.phone}")
        if contact.email and not re.fullmatch(r"[^@\s]+@[^@\s]+\.[^@\s]+", contact.email):
            raise ValueError(f"Invalid email: {contact.email}")
        if any(c.name.lower() == contact.name.lower() for c in self.contacts):
            raise ValueError(f"Contact '{contact.name}' already exists")
        self.contacts.append(contact); self.save(); return contact

    def search(self, query: str):
        q = query.lower()
        return [c for c in self.contacts
                if q in c.name.lower() or q in c.city.lower() or q in c.phone]

    def delete(self, name: str):
        before = len(self.contacts)
        self.contacts = [c for c in self.contacts if c.name.lower() != name.lower()]
        if len(self.contacts) == before:
            raise KeyError(f"No contact named '{name}'")
        self.save()

    def list_all(self):
        return sorted(self.contacts, key=lambda c: c.name.lower())

def demo():
    import tempfile
    with tempfile.TemporaryDirectory() as tmp:
        book = ContactBook(Path(tmp) / "contacts.json")
        book.add(Contact("Aarav Sharma", "+91 98765 43210", "aarav@example.com", "Patna"))
        book.add(Contact("Priya Nair", "+91 91234 56789", "priya@example.com", "Kochi"))
        book.add(Contact("Rohan Verma", "+91 99887 76655", "", "Patna"))
        print("All contacts:")
        for c in book.list_all():
            print(" ", c)
        print("\nSearch 'patna':")
        for c in book.search("patna"):
            print(" ", c)
        book.delete("Rohan Verma")
        print(f"\nAfter deleting Rohan: {len(book.contacts)} contacts left")

if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__)
    sub = ap.add_subparsers(dest="cmd")
    p = sub.add_parser("add"); p.add_argument("name"); p.add_argument("phone")
    p.add_argument("--email", default=""); p.add_argument("--city", default="")
    sub.add_parser("list")
    p = sub.add_parser("search"); p.add_argument("query")
    p = sub.add_parser("delete"); p.add_argument("name")
    ap.add_argument("--demo", action="store_true")
    args = ap.parse_args()
    if args.demo or not args.cmd:
        demo()
    else:
        book = ContactBook()
        try:
            if args.cmd == "add":
                print("Added:", book.add(Contact(args.name, args.phone, args.email, args.city)))
            elif args.cmd == "list":
                print("\n".join(str(c) for c in book.list_all()) or "No contacts yet.")
            elif args.cmd == "search":
                print("\n".join(str(c) for c in book.search(args.query)) or "No matches.")
            elif args.cmd == "delete":
                book.delete(args.name); print(f"Deleted {args.name}")
        except (ValueError, KeyError) as e:
            print("Error:", e)
