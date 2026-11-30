# Contributing to AgriConnect TN

Thank you for wanting to help! This project is built in the open by someone who is learning, so questions and small contributions are just as welcome as big ones.

## Ways to contribute

- **Report a bug.** Open an issue with what you did, what you expected, and what happened (paste the log, starting from the last `Caused by:` line).
- **Improve the docs.** If a step in the README or onboarding guide confused you, fixing it helps the next person.
- **Suggest a feature.** Open an issue first so we can agree on the idea before you write code.
- **Write code.** Pick an open issue, comment that you'd like to work on it, then follow the steps below.

## Setting up

Follow [Getting started](README.md#getting-started) in the README. If you're new to Spring Boot, read the [onboarding guide](docs/03_onboarding/ONBOARDING.md) first.

## Making a change

1. **Fork** the repository and clone your fork.
2. **Create a branch** from `feature/foundation` (the active branch for now):
   ```bash
   git checkout feature/foundation
   git checkout -b fix/short-description     # or feature/short-description
   ```
3. **Make your change**, keeping it small and focused on one thing.
4. **Check it**:
   ```bash
   ./mvnw test          # Windows: mvnw.cmd test
   ```
   Then run the app and make sure it starts cleanly.
5. **Commit** with a clear message saying what and why:
   ```
   add validation for harvest date in listing request
   ```
6. **Push** and open a **pull request**. Describe what changed, why, and how you tested it.

## Code guidelines

- **Package by feature** (`listing/`, `user/`). Shared code goes in `common/`.
- **Layers:** controller → service → repository. Business rules live in services.
- **Constructor injection only.** No `@Autowired` on fields.
- **Return DTOs** from controllers, never JPA entities.
- **Errors:** throw an exception (for example `ResourceNotFoundException`). `GlobalExceptionHandler` turns it into the standard JSON error.
- **Database changes** go in a **new** Flyway file (`V<n>__description.sql`). Never edit a migration that has already been merged.
- **Formatting:** IntelliJ default style. Run *Reformat Code* (Ctrl+Alt+L) and *Optimize Imports* (Ctrl+Alt+O) before committing.
- **Comments** explain *why*, not *what*.

## Never commit

- Passwords, API keys, tokens, or `.env` files
- Build output (`target/`) or IDE folders (`.idea/`)

If you accidentally commit a secret, tell the maintainer straight away. The secret must be changed, because removing the commit isn't enough.

## Code of Conduct

By taking part, you agree to follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## License

By contributing, you agree that your contributions will be licensed under the project's [MIT License](LICENSE).
