<h1 align="center">AgriConnect TN</h1>

<p align="center">
  <b>A pre-harvest marketplace that connects Tamil Nadu farmers with buyers, before the crop is even harvested.</b>
</p>

<p align="center">
  <img alt="Java 21" src="https://img.shields.io/badge/Java-21-orange">
  <img alt="Spring Boot 4" src="https://img.shields.io/badge/Spring%20Boot-4.0-6DB33F">
  <img alt="PostgreSQL 16" src="https://img.shields.io/badge/PostgreSQL-16-336791">
  <img alt="Status: in development" src="https://img.shields.io/badge/status-in%20development-yellow">
  <img alt="License: MIT" src="https://img.shields.io/badge/license-MIT-blue">
  <img alt="PRs welcome" src="https://img.shields.io/badge/PRs-welcome-brightgreen">
</p>

<p align="center">
  <a href="#about">About</a> ·
  <a href="#tech-stack">Tech stack</a> ·
  <a href="#getting-started">Getting started</a> ·
  <a href="#project-structure">Project structure</a> ·
  <a href="#roadmap">Roadmap</a> ·
  <a href="#contributing">Contributing</a> ·
  <a href="#license">License</a>
</p>

---

## About

Small farmers often sell at harvest time, when prices are lowest and they have the least room to negotiate. **AgriConnect TN** lets them plan sales earlier:

- **Farmers** (or facilitators helping them) post a listing for a crop **before harvest**: what, roughly how much, and when.
- **Buyers** browse listings and make offers with an **upfront price**.
- **The farmer always decides** which offer to confirm.
- After the sale, the outcome (price, ratings) is recorded, building a fair **price reference** over time.

```
Draft → Posted → Interest received → Confirmed → Fulfilled
```

This is also a **learning-in-public project**. I'm building it step by step while learning Java, Spring Boot, Docker and Git, and documenting every part, including the errors, in a [build diary](docs/02_build-diary). If you're learning too, you're very welcome here.

## Tech stack

| Layer | Technology |
|---|---|
| Backend API | Java 21, Spring Boot 4 (Web MVC, Data JPA, Validation) |
| Database | PostgreSQL 16 (Docker), Flyway migrations |
| API docs | springdoc-openapi (Swagger UI) |
| Build | Maven (wrapper included) |
| Web app *(planned)* | React, TypeScript, Tailwind CSS |
| Mobile app *(planned)* | React Native (Expo) |

## Getting started

### Prerequisites

| Tool | Version | Check with |
|---|---|---|
| JDK | 21 or newer | `java -version` |
| Docker Desktop | any recent | `docker --version` |
| Git | any recent | `git --version` |

You don't need to install Maven: the project includes the Maven wrapper (`mvnw`).
Any IDE works. The guides use [IntelliJ IDEA](https://www.jetbrains.com/idea/) (Community edition is free).

### 1. Get the code

```bash
git clone https://github.com/SREENIVASAN-PRASANTH/AgriConnectTN.git
cd AgriConnectTN
git checkout feature/foundation   # active development branch for now
```

### 2. Start the database

```bash
docker compose up -d
```

This starts PostgreSQL on `localhost:5432` with a local-only database `agriconnect` (user `agriconnect`, password `localdev`). These values only work on your own machine.

### 3. Run the app

**From IntelliJ:** open the folder, wait for Maven to finish, then run `AgriconnectApplication`.

**From a terminal:**

```bash
# macOS / Linux
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The app uses the `dev` profile by default, so no extra setup is needed.

### 4. Check it works

| Open | You should see |
|---|---|
| http://localhost:8080/hello | `AgriConnect is running` |
| http://localhost:8080/swagger-ui.html | The interactive API page |

On Windows PowerShell, use `curl.exe` (not `curl`):

```powershell
curl.exe http://localhost:8080/hello
```

### 5. Run the tests

```bash
./mvnw test        # Windows: mvnw.cmd test
```

The database container must be running.

> **Something not working?** See the troubleshooting table in the [onboarding guide](docs/03_onboarding/ONBOARDING.md#13-common-problems-and-fixes), or [open an issue](https://github.com/SREENIVASAN-PRASANTH/AgriConnectTN/issues).

## Configuration

Settings are split by **profile**:

| File | Used for |
|---|---|
| `application.properties` | Shared settings |
| `application-dev.properties` | Local development (default) |
| `application-prod.properties` | Production. Holds **no secrets**, only placeholders |

In production, values come from environment variables:

| Variable | Example |
|---|---|
| `SPRING_PROFILES_ACTIVE` | `prod` |
| `DB_URL` | `jdbc:postgresql://db.example.com:5432/agriconnect` |
| `DB_USERNAME` | `agriconnect_app` |
| `DB_PASSWORD` | *(set on the server, never committed)* |

The app **refuses to start** in production if any of these are missing, malformed, or pointing at `localhost`.

## Project structure

```
src/main/java/com/agriconnect/agriconnect/
├── AgriconnectApplication.java   # entry point
├── HealthController.java         # GET /hello
└── common/
    ├── config/                   # validated settings, startup checks
    └── error/                    # one JSON error format (RFC 9457 Problem Details)
src/main/resources/
├── application*.properties       # shared, dev and prod settings
└── db/migration/                 # Flyway SQL migrations (V1, V2, ...)
docs/
├── 01_project-report/            # the product idea: report and slides
├── 02_build-diary/               # how it was built, part by part (PDF)
└── 03_onboarding/                # guide for new developers
```

The code is organised **by feature** (`user/`, `listing/` and so on as they arrive), with shared building blocks in `common/`. Each feature follows **controller → service → repository**.

New to Java or Spring? Start with the **[onboarding guide](docs/03_onboarding/ONBOARDING.md)**. It explains every file and why it's there.

## Roadmap

- [x] Spring Boot project with PostgreSQL in Docker
- [x] Database migrations with Flyway
- [x] Swagger UI for API docs
- [x] One consistent error format (Problem Details)
- [x] Dev and prod profiles, secrets in environment variables
- [x] Startup validation of production settings (fail fast)
- [ ] Security baseline (Spring Security, deny by default)
- [ ] Integration tests with Testcontainers, CI with GitHub Actions
- [ ] Users and login (BCrypt, JWT, roles)
- [ ] Harvest listings
- [ ] Offers, confirmation, outcomes and ratings
- [ ] Web app (React + TypeScript)
- [ ] Mobile app (React Native + Expo)

## Documentation

| Document | For |
|---|---|
| [Onboarding guide](docs/03_onboarding/ONBOARDING.md) | New developers: how the app works and why |
| [Build diary](docs/02_build-diary) | Step-by-step story of each change, errors included, with interview questions |
| [Project report and slides](docs/01_project-report) | The product idea and research |

## Contributing

Contributions of every size are welcome, from fixing a typo to building a feature. **Beginners especially:** if something in the docs confused you, that's a great first issue.

1. Read [CONTRIBUTING.md](CONTRIBUTING.md).
2. Look for [open issues](https://github.com/SREENIVASAN-PRASANTH/AgriConnectTN/issues), or open one to discuss your idea.
3. Fork, create a branch, make your change, and open a pull request.

Please follow the [Code of Conduct](CODE_OF_CONDUCT.md) in all project spaces.

## License

This project is licensed under the **MIT License**. See [LICENSE](LICENSE) for the full text.

In short: you may use, copy, modify and share this code, including commercially, as long as you keep the copyright and license notice. The software comes with no warranty.

## Author

**Prasanth S** · [GitHub @SREENIVASAN-PRASANTH](https://github.com/SREENIVASAN-PRASANTH)

If this project helps you learn, a ⭐ on the repository is appreciated.
