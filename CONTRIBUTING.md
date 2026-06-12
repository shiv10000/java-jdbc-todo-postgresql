# Contributing

Thank you for taking interest in improving TodoList JDBC.

## How To Contribute

1. Fork the repository.
2. Create a new branch for your change.
3. Make focused changes.
4. Test the application locally.
5. Open a pull request with a clear description.

## Local Setup Checklist

- Install Java, Maven, and PostgreSQL.
- Copy `src/main/resources/database.properties.example` to `src/main/resources/database.properties`.
- Add your local PostgreSQL credentials.
- Run `mvn clean package`.

## Pull Request Guidelines

- Keep changes small and easy to review.
- Do not commit local secrets or `database.properties`.
- Update documentation when changing behavior.
- Prefer clear names for classes, methods, and variables.
- Mention any database changes in `DATABASE_SCHEMA.sql`.

## Issue Guidelines

When opening an issue, include:

- What you expected to happen.
- What actually happened.
- Steps to reproduce the issue.
- Java, Maven, and PostgreSQL versions if relevant.
