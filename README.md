<p align="center">
    <img width="120" height="120" alt="LOGIC" src="https://github.com/user-attachments/assets/1d285e27-3919-4f32-9e1a-3001296842c4" />
</p>

<h1 align="center">CrudFeed LOGIC</h1>

<p align="center">
  Shared domain layer and foundation for all CrudFeed versions.<br>
</p>

<br>

<p align="center">
  <img src="https://img.shields.io/badge/Type-Logic_Library-brightgreen?style=for-the-badge&logo=git&logoColor=white" alt="Type">
  <img src="https://img.shields.io/badge/Version-1.0-blue?style=for-the-badge&logo=git&logoColor=white" alt="LOGIC Version">
</p>

<br>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat-square&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/Linux-FCC624?style=flat-square&logo=linux&logoColor=black" alt="Linux">
</p>

---

## 🧱 What's Inside

The core module provides:

- **Services** — Business logic for authentication, messages, moderation, posts, and users
- **Utilities** — Password hashing (`PasswordUtil`)

All standardized, no shortcuts. Single source of truth for the domain.

<br>

**How work Data, Logic and Protocol libraries**

```
 ┌──────────────────────────────────────────────┐
 │                   Services                   │ ← Auth, Message, Mod, Post, User
 └──────────────────────┬───────────────────────┘
                        ▼
 ┌──────────────────────────────────────────────┐
 │                 Repositories                 │ ← Message, Mod, Post, User
 └──────────────────────┬───────────────────────┘
                        ▼
 ┌──────────────────────────────────────────────┐
 │             Entities / Models / DTOs         │ ← Message, Post, Role, User, FriendFlags
 └──────────────────────┬───────────────────────┘     ▲
                        ▼                             │  ┌──────────────────────┐
                  ┌────────────┐                      └──┤      Utilities       │
                  │ PostgreSQL │                         │ (HibernateUtil,      │
                  └────────────┘                         │  PasswordUtil)       │
                                                         └──────────────────────┘
```

---

## 📦 Getting Started

### 1. Clone `CrudFeed-LOGIC`

```bash
git clone https://github.com/CrudFeed/CrudFeed-LOGIC.git
cd CrudFeed-LOGIC
```

### 2. Build and install

```bash
mvn clean install
```

### 3. Add dependency to your server

```xml
<dependency>
  <groupId>org.crudfeed</groupId>
  <artifactId>logic</artifactId>
  <version>1.0</version>
</dependency>
```

---

## 🏗️ Module Structure
```
src/main/java/org/crudfeed/logic/
├── service/          ← Business logic services
└── util/             ← Utilities (PasswordUtil)
```

---

## 💡 Design Principles

- **Single Responsibility** — Each layer has one job
- **Testability** — Repositories are mockable, services are testable
- **Reusability** — One implementation, multiple consumers

---

## 🚧 Status

Active development. Used as the foundation for all CrudFeed clients.

---

## 📄 License

This project is licensed under the GNU Affero General Public License v3.0 — see the [LICENSE](LICENSE) file for details.
