# AgriConnect TN build diary

I'm learning Java, Spring Boot, Docker and Git by building AgriConnect TN, a pre-harvest listing and buyer-matching platform for Tamil Nadu farmers. Each part of this diary records what I built, why, every error I hit, and what not to do, so I can revise quickly and others can learn alongside me.

| Part | Dates | Title | What it covers | LinkedIn |
|---|---|---|---|---|
| [1](part-01_2026-11-03_no-code-to-running-app.pdf) | 3 to 5 Nov 2026 | From no code to a running app | Spring Boot project, PostgreSQL in Docker, the time zone error, first push to GitHub | _add link_ |
| [2](part-02_2026-11-25_branch-and-flyway.pdf) | 25 Nov 2026 | A safe branch and a database I control | Working on a branch, Flyway migrations, the checksum mismatch error, organising commits and docs | _add link_ |
| [3](part-03_2026-11-27_error-handling-and-interview-prep.pdf) | 27 Nov 2026 | One shape for every error | Swagger UI, global error handling with Problem Details, the missing @RestControllerAdvice, plus 18 interview questions with detailed answers | _add link_ |
| [4](part-04_2026-11-28_profiles-and-secrets.pdf) | 28 Nov 2026 | One app, many places to run it | Dev and prod profiles, secrets in environment variables, fail fast, reading healthy and failed logs, plus 14 interview questions with answers | _add link_ |
| [5](part-05_2026-11-30_startup-config-checks.pdf) | 30 Nov 2026 | An app that checks itself before it starts | Checked settings with @ConfigurationProperties and @Validated, a prod-only guard against a local database, three typos and a wrong prediction, plus 12 interview questions with answers | _add link_ |

## How the files are named

`part-NN_YYYY-MM-DD_short-topic.pdf`

- `part-NN` matches the part number on LinkedIn and keeps the files in order.
- The date is when that part starts.
- No spaces, so no quotes are needed in commands.

The project report and slides (the idea behind the app) are in [`../01_project-report`](../01_project-report).
