<h1 align="center">🧭 Yagyasena</h1>
<p align="center"><b>Journey tracking and emergency SOS backend</b></p>

<p align="center">
  A REST backend that lets users record journeys, store GPS history, keep emergency contacts,<br/>
  and trigger SOS events that are never lost, even if the journey is deleted.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/PostgreSQL-17-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" />
  <img src="https://img.shields.io/badge/Hibernate-JPA-59666C?style=for-the-badge&logo=hibernate&logoColor=white" />
  <img src="https://img.shields.io/badge/Status-In_progress-yellow?style=for-the-badge" />
</p>

---

## 🎯 The idea

People travel alone without an easy way to share progress or report an emergency. Yagyasena is the backend for that: it keeps a **historical trail of GPS points for each journey**, and lets a user **raise an SOS at any time**, with or without an active journey, so the emergency location is always recorded.

---

## 🚦 Project status

| Module | Status |
|---|---|
| Users, Contacts | ✅ Done |
| Journeys, Locations | ✅ Done and tested with Postman |
| Global exception handling | ✅ Done |
| SOS | 🟡 Built, final testing in progress |
| Spring Security, JWT, BCrypt | ⏳ Next |
| Frontend, notifications | ⏳ Planned |

---

## 📐 Business rules the backend enforces

These are the part I'm proudest of: the rules live in the service layer, not in the frontend.

| Journey | Location history | SOS |
|---|---|---|
| One **active** journey per user | Every GPS update is a **new record**, never an overwrite | Can be triggered **without** a journey |
| Status: `ACTIVE → COMPLETED / CANCELLED` | Server generates the timestamp | Can only link to **your own** journey |
| An active journey can't be deleted | Only added to **active** journeys | **Survives** journey deletion (its journey link becomes null) |
| Only the owner can read or change it | Returned in chronological order | Defaults to `TRIGGERED`, newest first in history |

```mermaid
stateDiagram-v2
    [*] --> ACTIVE: create journey
    ACTIVE --> COMPLETED: complete
    ACTIVE --> CANCELLED: cancel
    COMPLETED --> [*]: delete
    CANCELLED --> [*]: delete
```

---

## 🗂️ Data model

```mermaid
erDiagram
    USER ||--o{ CONTACT : has
    USER ||--o{ JOURNEY : takes
    USER ||--o{ SOS : triggers
    JOURNEY ||--o{ LOCATION : records
    JOURNEY |o--o{ SOS : "optionally linked"
```

UUIDs are used as primary keys.

---

## 🧱 Architecture

```mermaid
flowchart LR
    F[Frontend] --> C[Controller]
    C --> S[Service]
    S --> R[Repository]
    R --> DB[(PostgreSQL)]
    S --> M[Mapper]
    M --> C
```

- **Controller → Service (interface + implementation) → Repository**, with DTOs in and out so entities are never exposed.
- **Central exception handling** returns one consistent error format instead of raw Java or Hibernate errors.

```json
{
  "timestamp": "2026-12-06T18:35:13",
  "statusCode": 409,
  "error": "Conflict",
  "message": "Location can only be added to an active journey",
  "path": "/journey/{journeyID}/locations"
}
```

---

## 🧠 Engineering decisions

**SOS records outlive journeys.** Deleting a journey runs in one `@Transactional` operation: the linked SOS records get their journey reference set to null, then the journey is deleted, and its locations go with it through the cascade. Emergency data is never lost, and a failure halfway can't leave things half-updated.

**Append-only location history.** Each GPS update is its own row, which gives a real journey trail instead of a single "last known position".

**Ownership checks in the service layer.** Every operation checks that the resource belongs to the requesting user, and linking an SOS to someone else's journey is rejected with `403`.

**Honest status codes.** `201` created, `204` deleted, `400` invalid input, `403` not your resource, `404` missing, `409` state conflict (for example, a second active journey).

---

## 🔌 API

<details>
<summary><b>View endpoints</b></summary>

| Area | Endpoints |
|---|---|
| **User** | `POST /user` · `GET/PUT/DELETE /user/{userID}` |
| **Contact** | `POST /contact` · `GET /contact` · `GET/PUT/DELETE /contact/{contactID}` |
| **Journey** | `POST /journey` · `GET /journey` · `GET/DELETE /journey/{journeyID}` · `PATCH /journey/{journeyID}/complete` · `PATCH /journey/{journeyID}/cancel` |
| **Location** | `POST /journey/{journeyID}/locations` · `GET /journey/{journeyID}/locations` |
| **SOS** | `POST /sos` · `GET /sos` · `GET /sos/{sosID}` |

**Save a GPS update**
```http
POST /journey/{journeyID}/locations?userID={userID}
{ "latitude": 22.7196, "longitude": 75.8577, "accuracy": 10.5 }
```

**Trigger an SOS without a journey**
```http
POST /sos?userID={userID}
{ "journeyID": null, "latitude": 22.7196, "longitude": 75.8577 }
```
</details>

---

## 🔐 Security: where it stands

**Current development limitation:** the APIs take a `userID` query parameter to identify the caller, so ownership checks exist but the identity itself isn't proven. **Spring Security with JWT and BCrypt is the next milestone**, after which the user will come from the token and the parameter goes away. Until then this is not meant for production use.

---

## 🛠️ Tech stack

Java 21 · Spring Boot · Spring Web · Spring Data JPA · Hibernate · PostgreSQL 17 · Maven · Jakarta Validation · Postman

---

## ▶️ Run it locally

```bash
git clone https://github.com/akshitasharma0683-dev/yagyasena.git
cd yagyasena
```
Create a database and set the connection as environment variables:
```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```
```bash
mvn spring-boot:run
```
The API runs at `http://localhost:8080`.

---

## 🗺️ Roadmap

- [ ] Spring Security, JWT authentication and BCrypt password hashing
- [ ] Automated tests with JUnit and Mockito
- [ ] Swagger / OpenAPI documentation
- [ ] Emergency contact notifications (SMS or messaging integration)
- [ ] Live route display on a map
- [ ] Docker and cloud deployment

---

## 👩‍💻 Author

**Akshita Sharma** · Java / Full-Stack Developer
[LinkedIn](https://www.linkedin.com/in/akshita-sharma-188773219/) · akshitasharma0683@gmail.com