# 📘 API JSON BODY TEMPLATES

This document contains ready-to-use JSON request bodies for the **Book** and **User** APIs.

---

## 📚 BOOK JSON TEMPLATE (POST Request Body)

```json
[
  {
    "isbn": "9780132350884",
    "bookName": "Clean Code"
  },
  {
    "isbn": "9780596009205",
    "bookName": "Head First Java"
  },
  {
    "isbn": "9780134685991",
    "bookName": "Effective Java"
  }
]
```

✔ Use this JSON inside POST request to `/api/books`
✔ `isbn` must be **unique** (Primary Key)

---

## 🧑‍🎓 USER JSON TEMPLATE (POST Request Body)

```json
[
  {
    "id": 1001,
    "name": "Krishna Patel",
    "email": "krishna@example.com",
    "type": "STUDENT",
    "finePending": 0.0
  },
  {
    "id": 2001,
    "name": "Dr. Meera Singh",
    "email": "meera@college.edu",
    "type": "TEACHING",
    "finePending": 120.0
  },
  {
    "id": 3001,
    "name": "Raj Verma",
    "email": "raj@college.edu",
    "type": "NON_TEACHING",
    "finePending": 30.0
  }
]
```

✔ Use this JSON inside POST request to `/api/users`
✔ `type` must match enum values exactly:
`STUDENT`, `TEACHING`, `NON_TEACHING`
✔ `finePending` is a float

---

## ⚠ IMPORTANT NOTES

| Field         | Rules                                      |
| ------------- | ------------------------------------------ |
| `isbn`        | Must be unique, stored as String           |
| `id`          | Must be unique for each user               |
| `type`        | MUST match enum values exactly (uppercase) |
| `finePending` | Float value, not integer                   |

---
