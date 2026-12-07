# Simply Flashcards

## 1. Project Title & Overview

Simply Flashcards is a desktop application for creating and studying personal flashcard sets.
It helps learners organize study material and review it in their preferred language.
Its primary users are students and other learners who want to create their own study sets.
The application uses Java 21, JavaFX, and MariaDB, with Maven for builds and tests.
The project ran for 16 weeks, organized into eight two-week sprints.

## 2. Product Vision

Give learners a simple way to put their study material in one place and review it in the language that suits them.

- Register, sign in, and access your own flashcard sets.
- Create sets and add question-and-answer cards in one or more languages.
- Study a set by revealing answers and moving between cards.
- Change the interface language independently of the language used to study a set.

For this project, success means a learner can sign in, create and study a multilingual set, and retrieve it later. The team should also be able to build and test the app from a fresh checkout. Shared sets, quizzes, and progress statistics were longer-term ideas outside this release.

## 3. Project Plan & Sprint Structure

The team used Scrum with two-week sprints. Trello held the product and sprint backlogs, Discord was used for communications and sharing progress and GitHub held the code and sprint evidence. Each subsection below describes its sprint goal and links the planning or review material available in the repository.

## 4. Sprint 1 – Project Planning & Vision

Planning: [Sprint 1 Trello board](https://trello.com/b/INADndXl).

The team defined the problem, target users, project vision, scope, risks, and responsibilities, then used the backlog to organize work. The product vision above captures the project's direction; the [Sprint 1 report](Documents/Sprint_Reports/Sprint_1/sprint1_report.md) records the planning contributions.

## 5. Sprint 2 – Requirements & Database

Planning: [Sprint 2 Trello board](https://trello.com/b/JkzLrK6s).

The core requirements were account registration and sign-in, personal flashcard sets, and a study flow. The [use-case diagram](Diagrams/usecase.png) shows the user interactions, and the [ER diagram](Diagrams/updated-er.png) shows the final data relationships.

MariaDB stores accounts, sets and cards. JUnit tests cover model and service behavior and validation; repository integration tests exercise database access. See the [Sprint 2 report](Documents/Sprint_Reports/sprint_2/sprint2_report.md).

The database contains three core tables and two translation tables:

- `users`: account details, account types and password hashes.
- `flashcard_sets`: flashcard sets and their data associated with their owners.
- `flashcards`: questions and answers associated with sets.
- `flashcard_set_translations`: localized set names and descriptions.
- `flashcard_translations`: localized card questions and answers.

A user can own multiple sets, and each set can contain multiple cards. Cascading deletion removes dependent records when their parent is deleted.

The database schema is defined in:

[flashcard_app_schema.sql](src/main/java/otpproju/flashcard_app_schema.sql)

## 6. Sprint 3 – UI Implementation & CI

Planning: The team did not create a Trello board for this sprint.

The JavaFX desktop interface provides registration, sign-in, a dashboard, set and card creation, and study screens. The UI calls services for validation and application rules; repositories handle JDBC access to MariaDB.

The [Jenkins pipeline](Jenkinsfile) builds with Maven, runs JUnit tests, and publishes test results and a JaCoCo coverage report. Coverage helps the team spot untested behavior. [GitHub Actions](.github/workflows/jacoco-pages.yml) also runs verification on pushes to `main`, and GitHub Pages hosts the coverage report. See the [Sprint 3 report](Documents/Sprint_Reports/sprint_3/sprint3_report.md).

- maven is called using the name `maven3`
- mariadb credentials should be saved under ID `flashcard-db`
- dockerhub credentials should be saved under ID `dockerhub`
- Required plugins: `HTML Publisher plugin`, `Docker Pipeline`, `Jacoco`
- Set the Jenkins global environment variable `DOCKERHUB_REPO` to the target repository, such as `sourini/g3-flashcard-app`. Docker must be available to the Windows agent.
- Enable `PUSH_IMAGE` when you want to publish the build-number tag and `latest`; publishing is off by default.
- For SonarQube analysis, configure the `SonarQubeServer` installation and the `sqtoken` secret-text credential. Check the analysis stage separately from the overall build result.
- Jenkins checks for repository changes every 20 minutes.


## 7. Sprint 4 – Docker Containerization

Planning: The team did not create a Trello board for this sprint.

The [Dockerfile](dockerfile) builds and packages the JavaFX app. [Docker Compose](compose.yaml) runs the app and MariaDB as separate services, waits for the database to be healthy, and keeps database data in a named volume. This gives the team a repeatable environment for development, testing, and demos. See the [Sprint 4 report](Documents/Sprint_Reports/sprint_4/sprint4_report.md) and [run instructions](#12-how-to-run-the-project).

## 8. Sprint 5 – UI Localization & Kubernetes

Planning: [Sprint 5 Trello board](https://trello.com/b/6ad640918021bf2e40d875ea).

### UI Localization

The application supports five languages, that the user can choose between using the applications language selector. Changing to the selected language dynamically updates the visible interface text. 

| Language | Locale Code | Text Direction |
| --- | --- | --- |
| English | en | left-to-right |
| Russian | ru | left-to-right |
| Korean | ko | left-to-right |
| Arabic | ar | right-to-left |
| Finnish | fi | left-to-right |


After signing in, use the language selector on the dashboard to change the interface language. In **Study Cards**, use the separate study-language selector to change card content without changing the menus.

Interface translations are loaded by [I18n.java](src/main/java/otpproju/config/I18n.java) from the [resource bundles](src/main/resources). JavaFX node orientation controls the Arabic layout, and Java's bidirectional text handling determines reading direction for card content.

The reproducible deployment documented here uses Docker Compose. See the [Sprint 5 report](Documents/Sprint_Reports/sprint_5/sprint5_report.md).

## 9. Sprint 6 – Database Localization

Planning: [Sprint 6 Trello board](https://trello.com/b/t7Y8XsQk).

When creating a flashcard set, select one or more supported content languages: English (`en`), Finnish (`fi`), Korean (`ko`), Arabic (`ar`), and Russian (`ru`). Enter a name and description for each. With one language, the app selects it as the default automatically; with multiple languages, choose a default.

In **Create a Card**, select a set and enter a question and answer in each of its configured languages. In **Study Cards**, sets with multiple languages show a selector with only their supported languages. The app initially selects the interface language if available, or the set default otherwise. Changing the study language changes the card content and study title without changing the interface language. If a requested card translation is missing, the app shows the default question and answer.

The Question and answer are stored in `flashcard_translations`. The set default is recorded in `flashcard_sets.default_language_code`, and set titles and descriptions are stored by language in `flashcard_set_translations`. The translation tables use `utf8mb4`. The app determines reading direction from displayed text, so Arabic content can be read with English menus.

Validate the design by creating a multilingual set, saving translated cards, reopening the set, and switching study languages. Check Arabic text direction and verify that a missing translation falls back to the set's default. See the [localization plan](Documents/database-localization-plan.md), [acceptance test plan](Documents/s7testtablet.odt), and [Sprint 6 report](Documents/Sprint_Reports/sprint_6/sprint6_report.md).

## 10. Sprint 7 – Quality Assurance

Planning: [Sprint 7 Trello board](https://trello.com/b/3UnpQikl).

The team used SonarQube to review code quality and identify maintainability and reliability issues. The goal was to address important findings, simplify the code, and preserve behavior through regression testing. The [statistical code review](Documents/Statistical%20Code%20Review%20Report.odt) contains analysis evidence.

The [test plan](Documents/sprint7-test-plan.md) covers functional workflows and non-functional checks such as usability, localization, startup, and stability. See the [Maven test output](Documents/s7mvntest.png), [bug tracker](Documents/BugTracker.md), [heuristic evaluation](Documents/Heuristic%20Evaluation%20Summary%20G3%20%281%29.pdf), [combined UAT results](Documents/sprint7-combined-uat-summary%283%29.md), and [Sprint 7 report](Documents/Sprint_Reports/Sprint_7/Sprint7_report.md).

## 11. Sprint 8 – Documentation & Finalization

Planning: [Sprint 8 Trello board](https://trello.com/b/o16oEcbH/sprint8g3)

- **GitHub documentation:** The team finalized the README using the course template. The [documentation index](Documents/README.md) brings together sprint reviews, ER and UML diagrams, code review and refactoring records, heuristic evaluation, and UAT results. The setup, testing, and localization sections serve as the user guide.
- **Final presentation:** The team prepared the 25-minute presentation using the course template, with a live application demo and a section for each member to explain and demonstrate their contribution.
- **Individual review:** Team members submitted their individual self- and peer-review forms.

### Final system architecture

```mermaid
flowchart LR
    UI[JavaFX screens] --> Services[Java services]
    Services --> Repos[Repositories]
    Repos --> DB[MariaDB]
    UI --> Bundles[UI resource bundles]
```


The desktop application uses local Java services and JDBC rather than a separate HTTP API. The [database schema diagram](Diagrams/dbschema2.png), [activity diagram](Diagrams/aktiviteettikaavio9696-3.pdf), and [UML project source](Diagrams/g3opt2uml2.mdj) supplement the architecture overview. For user instructions, see [UI Localization](#ui-localization) and the [run instructions](#12-how-to-run-the-project).

## 12. How to Run the Project

### Prerequisites for running locally

- Java JDK 21+
- Maven
- MariaDB
- Git
- IDE, such as IntelliJ IDEA (optional)

### Run Locally

1. Clone the repository.
2. Set up the MariaDB database using the provided database script located in [flashcard_app_schema.sql](src/main/java/otpproju/flashcard_app_schema.sql).
3. Configure the database connection in the project. Rename the provided .env.example to .env and edit your mariadb credentials in it.
4. Open the project root in console and build the project using Maven: `mvn clean install`
5. Run the JavaFX application: `mvn javafx:run`
6. The application will launch and can be used through the JavaFX interface.

### Run with Docker Compose on Windows

1. Start Docker Desktop and Xming. The app container sends its JavaFX window to the Windows host through `DISPLAY=host.docker.internal:0.0`.
2. Copy `.env.example` to `.env` and set `DOCKER_DB_PASSWORD` and `DOCKER_DB_ROOT_PASSWORD`. Compose configures the app's database connection automatically.
3. From the repository root, pull the [published app image](https://hub.docker.com/r/sourini/g3-flashcard-app) and start both services:

```sh
docker compose pull app
docker compose up -d --no-build
```

To build from the local checkout instead, run `docker compose up -d --build`. To stop both services, run `docker compose down`. The named database volume is retained, and the schema initialization script runs when MariaDB initializes a fresh volume.

## 13. Testing Instructions

From the repository root, run `mvn test` to execute the test suite. Configure the MariaDB test database and credentials as described in the run instructions before running database integration tests. Run `mvn clean verify` for a clean build and verification.

Open the local coverage report at `target/site/jacoco/index.html`, or view the [published JaCoCo report](https://sourini.github.io/G3-OTP-Project/). For manual checks and timing scenarios, use the [Sprint 7 test plan](Documents/sprint7-test-plan.md).

## 14. Repository Structure

| Path | Purpose |
| --- | --- |
| [src/main/java/otpproju](src/main/java/otpproju) | JavaFX screens, services, repositories, models, and database schema |
| [src/main/resources](src/main/resources) | Interface translations and styling |
| [src/test/java](src/test/java) | Automated tests |
| [Documents](Documents) | Project documentation |
| [Diagrams](Diagrams) | Architecture and design diagrams |
| [Jenkinsfile](Jenkinsfile), [dockerfile](dockerfile), [compose.yaml](compose.yaml) | Build, testing, and container configuration |

## 15. Authors

### Team members:

- Juli Javanainen - Database creation and development, SQL query writing, DB schema and ER design, Jenkinsfile
- Tuomas Kolari - Database development, Document creation and updation, Docker, Diagrams
- Frans Rastas - Backend dev, Testing, Maven, Jenkins, Docker, Documentation, Troubleshooting
- Olivia Toratti - Frontend Development, JavaFX GUI Development, UI Design, Application Testing

### Course Information:
OTP2 - Software Engineering Project (TX00EY27-3013)
Fall semester, 2026
