# AgriConnect TN: new developer onboarding

Welcome! This guide is for someone who knows **Java basics** (classes, objects, methods, interfaces, exceptions) and is **just starting with Spring Boot**. Read it top to bottom once. By the end you should be able to run the app, find any file, and understand why the code looks the way it does.

> Status: the **foundation** is built (branch `feature/foundation`). There are no business features yet (no users, no listings). That's on purpose: we build it like a house, foundation first.

---

## 1. What we are building

**AgriConnect TN** is a pre-harvest marketplace for Tamil Nadu farmers.

- A farmer (or a facilitator helping them) posts a **listing** for a crop *before* harvest: what crop, roughly how much, and when.
- **Buyers** see listings and make offers with an upfront price.
- The **farmer always decides** which offer to confirm.
- After the sale, the outcome (final price, ratings) is recorded, which helps future price references.

A listing moves through these states:

```
Draft → Posted → Interest received → Confirmed → Fulfilled
```

The idea, research and screens are in [`docs/01_project-report`](../01_project-report) (report + slides).

The full product will have three parts:

| Part | Technology | Status |
|---|---|---|
| Backend API | Java 21, Spring Boot 4, PostgreSQL | **In progress** (this repo) |
| Web app | React + TypeScript + Tailwind | Planned |
| Mobile app | React Native (Expo) | Planned |

The web and mobile apps will both talk to the same backend API, so all the rules live in one place: here.

---

## 2. The tools, and why each one

| Tool | What it does | Why we chose it |
|---|---|---|
| **Java 21** | The language | Long-term support (LTS) version, with modern features like `record` |
| **Spring Boot 4** | A framework that builds and wires the app for us | Industry standard for Java backends: web server, database, validation, security all included |
| **Maven** (`mvnw`) | Downloads libraries and builds the app | `pom.xml` lists every library. `mvnw` is a wrapper, so everyone uses the same Maven version without installing it |
| **PostgreSQL 16** | The database | Reliable, free, and strong with data rules (constraints) |
| **Docker** | Runs PostgreSQL in a container | Nobody installs PostgreSQL by hand. One command gives everyone the same database |
| **Flyway** | Runs database change scripts in order | The database structure is versioned in Git, like code |
| **Hibernate / JPA** | Maps Java classes to database tables | Less hand-written SQL for normal reads and writes |
| **springdoc (Swagger UI)** | A web page that lists and tests our API | You can try the API in a browser, no extra tools |
| **IntelliJ IDEA** | The editor | Best Java support. All steps in this guide use it |
| **Git + GitHub** | Version control | Every change is saved, explained and reviewable |

### Spring Boot in one paragraph

In plain Java you write `new` for every object and connect them yourself. In Spring, you mark classes with **annotations** (like `@RestController` or `@Component`), and at startup Spring **creates those objects for you** (they're called **beans**) and passes them to whoever needs them. This is called **dependency injection**. Spring Boot adds sensible defaults on top: add the PostgreSQL driver and a URL, and it sets up the database connection by itself. That's why our app has very little setup code.

---

## 3. Run it on your machine

### Prerequisites

- **JDK 21** or newer (IntelliJ can download one: *File → Project Structure → SDK → Download JDK*)
- **Docker Desktop**, running
- **IntelliJ IDEA** (Community is fine)
- **Git**

### Steps

1. **Clone and switch to the working branch**
   ```
   git clone https://github.com/SREENIVASAN-PRASANTH/AgriConnectTN.git
   cd AgriConnectTN
   git checkout feature/foundation
   ```
2. **Open the folder in IntelliJ.** It detects `pom.xml` and downloads the libraries. Wait for the progress bar at the bottom to finish. If the code shows red, open the **Maven** tool window on the right and click **Reload** (the circular arrows).
3. **Start the database**
   ```
   docker compose up -d
   ```
   This reads `docker-compose.yaml` and starts PostgreSQL on port 5432 with database `agriconnect`, user `agriconnect`, password `localdev`. Those values only work on your own laptop, so they are safe to keep in Git.
4. **Run the app.** Open `src/main/java/com/agriconnect/agriconnect/AgriconnectApplication.java` and click the green ▶ next to `main`.
5. **Check it works**
   - In the Run window, the last line should be like `Started AgriconnectApplication in 9.7 seconds`.
   - Browser: http://localhost:8080/hello shows `AgriConnect is running`.
   - Browser: http://localhost:8080/swagger-ui.html shows the API page.

> On Windows PowerShell, type `curl.exe`, not `curl` (PowerShell has its own `curl` that behaves differently):
> `curl.exe http://localhost:8080/hello`

### How to read the startup log

Read it like a checklist. A healthy start has:

| Look for | It means |
|---|---|
| No `ERROR` and no long red stack trace | Nothing failed |
| `falling back to 1 default profile: "dev"` | Dev settings were loaded |
| `HikariPool-1 - Start completed` | Connected to PostgreSQL |
| `Schema "public" is up to date` | Flyway checked the migrations |
| `Started AgriconnectApplication` | The app is running |

If it fails, **don't read from the top**. Scroll to the **last `Caused by:`** line. That's the real reason. Everything above it is how the failure spread.

---

## 4. Where everything lives

```
AgriConnectTN/
├── pom.xml                        ← list of libraries + Java version
├── mvnw, mvnw.cmd, .mvn/          ← Maven wrapper (don't edit)
├── docker-compose.yaml            ← local PostgreSQL
├── .gitignore                     ← files Git must never save (build output, IDE files, .env)
├── docs/
│   ├── 01_project-report/         ← the product idea (report + slides)
│   ├── 02_build-diary/            ← how the app was built, part by part (PDFs)
│   └── 03_onboarding/             ← this guide
└── src/
    ├── main/
    │   ├── java/com/agriconnect/agriconnect/
    │   │   ├── AgriconnectApplication.java   ← starting point (main method)
    │   │   ├── HealthController.java         ← GET /hello, "is the app alive?"
    │   │   └── common/                       ← code shared by every feature
    │   │       ├── config/
    │   │       │   ├── DatabaseSettings.java     ← checks DB settings at startup
    │   │       │   └── ProdDatabaseCheck.java    ← prod only: no local database
    │   │       └── error/
    │   │           ├── GlobalExceptionHandler.java  ← turns every error into one JSON shape
    │   │           └── ResourceNotFoundException.java ← "thing not found" (404)
    │   └── resources/
    │       ├── application.properties        ← settings shared by every environment
    │       ├── application-dev.properties    ← settings for your laptop
    │       ├── application-prod.properties   ← settings for the real server (no secrets!)
    │       └── db/migration/
    │           └── V1__init.sql              ← first Flyway migration
    └── test/java/com/agriconnect/agriconnect/
        └── AgriconnectApplicationTests.java  ← checks the whole app can start
```

**Rule of thumb:** Java code goes in `src/main/java`, settings and SQL in `src/main/resources`, tests in `src/test/java`. Maven expects exactly this layout, so don't move these folders.

### How packages are organised

We use **package by feature**: each business area gets its own package, with everything for that feature inside it. Shared building blocks go in `common`.

```
com.agriconnect.agriconnect
├── common/        ← shared: config, errors, and later security
├── user/          ← (planned) everything about users and login
└── listing/       ← (planned) everything about harvest listings
```

Inside a feature package, the files will follow the same pattern:

```
listing/
├── ListingController.java   ← web layer: URLs, JSON in and out
├── ListingService.java      ← business rules ("only the owner can edit")
├── ListingRepository.java   ← database access
├── Listing.java             ← the entity (maps to the listings table)
└── dto/                     ← request and response shapes (what the API shows)
```

**Why by feature, not by type** (all controllers in one folder, all services in another)? When you work on listings, everything you need is in one folder. Features stay separate, so a change to listings can't accidentally break users. It also makes it easy to split the app later if it grows.

---

## 5. How the app starts (step by step)

When you press ▶, this is what happens, in order:

```
1. main() runs
   └─ sets the time zone to UTC, then calls SpringApplication.run(...)
2. Spring Boot reads settings
   └─ application.properties, then the active profile's file on top (dev by default)
3. Spring scans our packages
   └─ finds @RestController, @Component, @RestControllerAdvice, @ConfigurationProperties classes
4. Database connection (DataSource + HikariCP pool) is created
5. Flyway runs any new migrations in db/migration
6. Hibernate (JPA) starts and checks entities match the tables (ddl-auto=validate)
7. Our own beans are created
   └─ in prod only: ProdDatabaseCheck → DatabaseSettings (checked) → stops if the DB is local
8. Tomcat (the built-in web server) starts on port 8080
9. "Started AgriconnectApplication" → ready for requests
```

If **any** step fails, the app stops right there. That's called **fail fast**: better to refuse to start than to run half-broken and fail when a real user arrives.

### Why the time zone line?

```java
TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
```

On our Windows laptops, Java reported a time zone name PostgreSQL didn't accept, and the app crashed at startup. Using UTC everywhere also avoids bugs with dates. The rule: **store and process times in UTC, and convert to the user's local time (IST) only when showing them.**

---

## 6. How a request flows

Right now there's only `/hello`, so the flow is short:

```
Browser / app  ──GET /hello──►  Tomcat  ──►  HealthController.hello()  ──►  "AgriConnect is running"
```

`HealthController` explained:

```java
@RestController                 // this class answers web requests and returns data (not HTML pages)
public class HealthController {

    @GetMapping("/hello")       // a GET request to /hello runs this method
    public String hello() {
        return "AgriConnect is running";   // Spring sends this back as the response body
    }
}
```

### The full flow, once features arrive

Every feature will use the same three layers. **Each layer only talks to the one below it.**

```
Request (JSON)
   │
   ▼
Controller   ← reads the URL and JSON, checks input format (@Valid), calls the service
   │
   ▼
Service      ← business rules: "only the farmer can confirm an offer", transactions
   │
   ▼
Repository   ← reads and writes the database (Spring Data JPA writes the SQL for us)
   │
   ▼
PostgreSQL
```

**Why layers?** Each one has a single job. You can test business rules without a web server, swap how data is stored without touching the rules, and always know where to look for something.

**If something goes wrong** at any layer, the exception travels up and `GlobalExceptionHandler` (section 8) turns it into a clean error response.

---

## 7. Settings, profiles and secrets

### Three settings files

| File | Used when | What's inside |
|---|---|---|
| `application.properties` | Always | App name, shared rules |
| `application-dev.properties` | On your laptop (the default) | Local Docker database, DEBUG logging |
| `application-prod.properties` | On the real server | Only **placeholders** like `${DB_URL:}`, Swagger turned off |

Spring loads the shared file first, then the **profile** file on top. If both set the same key, the profile file wins.

The shared file:

```properties
spring.application.name=agriconnect
spring.jpa.open-in-view=false        # database work must happen inside services, not while writing JSON
spring.jpa.hibernate.ddl-auto=validate  # Hibernate only CHECKS tables. Flyway creates them.
spring.profiles.default=dev          # if nobody chooses a profile, use dev
```

### How prod gets its values

```
Server sets environment variable      application-prod.properties          Read by
DB_URL=jdbc:postgresql://...     →    spring.datasource.url=${DB_URL:}  →  Spring + DatabaseSettings
```

`${DB_URL:}` means "the value of the environment variable `DB_URL`, or empty if it isn't set". The real password **never** goes in a file in Git. Anyone who can see the repo can read every commit ever made, and deleting a password later doesn't remove it from history.

To choose prod, the server sets `SPRING_PROFILES_ACTIVE=prod`.

### Startup checks for prod

`DatabaseSettings` is a **record** (a small, read-only data class) that Spring fills from `spring.datasource.*`, then checks:

```java
@Validated                                             // run the checks below at startup
@ConfigurationProperties(prefix = "spring.datasource") // fill from spring.datasource.url, .username, .password
public record DatabaseSettings(
        @NotBlank(message = "DB_URL is missing")
        @Pattern(regexp = "^jdbc:postgresql://.+", message = "DB_URL must start with jdbc:postgresql://")
        String url,
        @NotBlank(message = "DB_USERNAME is missing") String username,
        @NotBlank(message = "DB_PASSWORD is missing") String password) {}
```

`ProdDatabaseCheck` exists only in prod (`@Profile("prod")`) and stops startup if the database URL points at `localhost`, which would be a setup mistake on a real server. Spring passes `DatabaseSettings` into its constructor. That's **constructor injection**, and it's how every class in this project gets what it needs.

To test prod locally: *Run → Edit Configurations → Environment variables* → `SPRING_PROFILES_ACTIVE=prod`. **Clear it afterwards**, or every run will be in prod mode.

---

## 8. Errors: one JSON shape for everything

Every error the API returns uses the same standard format, **Problem Details** (RFC 9457). This matters for the web and mobile apps: they handle one shape, not ten.

```json
{
  "type": "about:blank",
  "title": "Validation failed",
  "status": 400,
  "detail": "Some fields are invalid",
  "instance": "/api/listings",
  "errors": { "cropName": "must not be blank" }
}
```

`GlobalExceptionHandler` makes this happen:

| Situation | Method | Status |
|---|---|---|
| Request JSON breaks a validation rule (`@Valid`) | `handleMethodArgumentNotValid` | 400, with an `errors` map per field |
| We throw `ResourceNotFoundException("Listing 42 not found")` | `handleNotFound` | 404 |
| Anything unexpected (a bug) | `handleUnexpected` | 500, a friendly message. The details go only to **our log** |

Key points:
- `@RestControllerAdvice` makes the class watch **every** controller. Without it, the class does nothing. (This happened during the build. See diary Part 3.)
- It extends `ResponseEntityExceptionHandler`, so Spring's own errors (wrong HTTP method, bad JSON) use the same format too.
- **Never show stack traces to users.** They reveal how the system works inside, which helps attackers.

---

## 9. The database and Flyway

- The database structure is changed **only** through SQL files in `src/main/resources/db/migration/`.
- Names follow `V<number>__<description>.sql` (two underscores): `V1__init.sql`, `V2__create_users.sql`, and so on.
- At startup, Flyway runs the files it hasn't run yet, in order, and records them in a table called `flyway_schema_history`.
- Hibernate then only **validates** (`ddl-auto=validate`): if a Java entity doesn't match the table, the app refuses to start.

**The golden rule: never edit a migration that has already run.** Flyway stores a checksum of each file, and if the file changes it stops with a "checksum mismatch" error. To change the database, add a **new** file (V2, V3...).

Right now `V1__init.sql` is just a starting point. Real tables (users, listings) come in V2 onwards.

Look inside the local database:
```
docker compose exec postgres psql -U agriconnect
\dt          -- list tables
\q           -- quit
```

---

## 10. How we write code (conventions)

### Code style
- **Formatting:** IntelliJ's default Java style. Press **Ctrl+Alt+L** to format a file and **Ctrl+Alt+O** to remove unused imports before committing.
- **Names:** classes `PascalCase` (`ListingService`), methods and variables `camelCase` (`findById`), constants `UPPER_SNAKE` (`MAX_PRICE`), packages lowercase.
- **Class names say the role:** `...Controller`, `...Service`, `...Repository`, `...Exception`, `...Settings`.
- **Comments explain *why*, not *what*.** `// UTC so PostgreSQL accepts the zone` is useful. `// set time zone` isn't.

### Spring habits
- **Constructor injection only.** Ask for dependencies in the constructor. No `@Autowired` on fields. Dependencies can then be `final`, and tests can just call `new`.
- **Records** for data that shouldn't change: settings, request and response objects (DTOs).
- **Never return entities directly from a controller.** Return a DTO, so we control exactly what the API shows (no password hashes leaking out).
- **Throw, don't return error codes.** For "not found", throw `ResourceNotFoundException`. The global handler formats it.
- **Settings through Spring properties**, never `System.getenv(...)` scattered in code.
- Database work goes inside **services**, not controllers (that's why `open-in-view=false`).

### Git workflow
- `main` is the stable branch. Work happens on **feature branches** (`feature/foundation`, `feature/harvest-listing`).
- **Small commits, one idea each**, with a message that says what and why:
  `fail fast at startup when prod database settings are missing or local`
- Always check before committing:
  ```
  git status
  git add <only the files you mean>
  git commit -m "..."
  git push
  ```
- **Never commit** passwords, `.env` files, `target/` or `.idea/`. `.gitignore` already blocks most of these. Still check `git status` every time.

---

## 11. What's built so far

| # | Change | What it gives us | Diary |
|---|---|---|---|
| 1 | Spring Boot project + PostgreSQL in Docker + `/hello` | A running app connected to a database | Part 1 |
| 2 | Feature branch + Flyway | Database changes versioned in Git | Part 2 |
| 3 | Swagger UI | A browser page to see and test the API | Part 3 |
| 4 | Global error handling | One JSON error shape, no stack traces leaked | Part 3 |
| 5 | Dev and prod profiles, secrets in environment variables | Same code runs safely on a laptop and a server | Part 4 |
| 5b | Startup checks for prod settings | Clear messages, prod can't point at a local DB | Part 5 |

Each diary part (in `docs/02_build-diary/`) explains why, how, every error hit, what not to do, and ends with interview questions and answers. **Reading Parts 1 to 5 in order is the best way to understand this codebase.**

## 12. What's coming next

1. **Security baseline:** Spring Security with *deny by default*: every endpoint is locked unless we open it on purpose. Returns 401 for anyone not logged in.
2. **Tests that use a real database** (Testcontainers) and **automatic checks on every push** (GitHub Actions).
3. **Users and login:** password login with BCrypt-hashed passwords, JWT tokens, roles (farmer, buyer, facilitator, admin).
4. **Listings:** the first real feature, following the controller → service → repository pattern above.
5. Then offers, confirmations, outcomes and ratings, and after that the web and mobile apps.

---

## 13. Common problems and fixes

| You see | Cause | Fix |
|---|---|---|
| `Connection refused` / Hikari can't connect | Database not running | Start Docker Desktop, then `docker compose up -d` |
| `Port 8080 was already in use` | The app is already running | Stop the other run (red ■ in IntelliJ) |
| `Port 5432 ... already allocated` | Another PostgreSQL is running | Stop it, or change the port in `docker-compose.yaml` |
| `Migration checksum mismatch` | Someone edited a migration that already ran | Undo the edit and put the change in a new `V<n>` file. Locally only, you can delete that row from `flyway_schema_history` |
| `invalid value for parameter "TimeZone"` | Old Windows time zone name | Already fixed in `main()`. Make sure you didn't remove the UTC line |
| `Binding to target DatabaseSettings failed` | A database setting is missing or wrong | Read `Property`, `Value` and `Reason` in the box. In prod, check the environment variables |
| Old error format `{"timestamp": ..., "path": ...}` | `@RestControllerAdvice` missing | Put it back on `GlobalExceptionHandler` |
| Red code everywhere after pulling | Libraries not downloaded | Maven tool window → Reload |
| Every run behaves like prod | `SPRING_PROFILES_ACTIVE=prod` left in the run configuration | Clear the Environment variables field |

---

## 14. Glossary

| Word | Plain meaning |
|---|---|
| **Annotation** | A label starting with `@` that tells Spring (or Java) how to treat a class, method or field |
| **Bean** | An object that Spring creates and manages for you |
| **Dependency injection** | Spring hands an object the other objects it needs, instead of the object creating them with `new` |
| **Constructor injection** | Doing that through the constructor's parameters (our standard) |
| **Controller** | The class that receives web requests |
| **Service** | The class that holds business rules |
| **Repository** | The class that talks to the database |
| **Entity** | A Java class mapped to a database table (`@Entity`) |
| **DTO** | Data Transfer Object: the shape of JSON going in or out of the API |
| **Profile** | A named set of settings (`dev`, `prod`) |
| **Migration** | A versioned SQL file that changes the database structure |
| **Fail fast** | Stop immediately, with a clear message, when something is wrong |
| **ProblemDetail** | Spring's class for the standard error JSON format |
| **Endpoint** | One URL + HTTP method the API answers, like `GET /hello` |
| **Environment variable** | A value set outside the code, by the computer or server running it |

---

## 15. Your first week

1. Run the app and open `/hello` and Swagger UI.
2. Read diary Parts 1 to 5 in `docs/02_build-diary/`.
3. Open each Java file in section 4 and read it with this guide next to it.
4. Try breaking things on purpose (and then undo it): remove `@RestControllerAdvice` and call `curl.exe -X POST http://localhost:8080/hello`; run with `SPRING_PROFILES_ACTIVE=prod` and no other variables; read each failure from the last `Caused by`.
5. Ask questions. There are no silly ones here. This whole project is built by learning in the open.

Repository: https://github.com/SREENIVASAN-PRASANTH/AgriConnectTN
