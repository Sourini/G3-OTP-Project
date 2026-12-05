# Simply Flashcards

## 1. Project Overview & Objectives

### Application Overview

Simply Flashcards is a Java-based desktop application designed for making flashcards and studying them easier.

Students can create flashcard sets, add individual flashcards, and study them using the application. Users can register and log in to manage their own accounts securely.

The application supports five interface languages: English, Finnish, Russian, Korean, and Arabic. It also supports multilingual flashcard sets, allowing users to store and study content in different languages.

The main technologies used are Java 21, JavaFX, Maven, MariaDB, Jenkins, Docker, and JDBC.

The project was developed over eight two-week sprints, as part of the OTP2 Software Engineering Project course.

### Problem Summary

There’s a need for efficient, easy-to-use software to help with studying. Traditional
flashcards are a great way to study but can easily become a hassle to manage.

The goal of the project is to create an application that lets users easily create, study, share, and modify flashcards and also track their progress and stats. The application will use a
database to store users, flashcards, and stats.

### Intended Users

The application has two primary users:

- Students - create, manage, and study their own flashcards.
- Teachers - create and manage their cards, and share card sets and quizzes

### Features

- User registration and login.
- Create flashcard sets.
- Add flashcards to sets.
- View personal flashcard sets.
- Study flashcards.
- Show answers and move between cards.
- Database storage for users, flashcard sets, and flashcards.
- Responsive desktop UI.

### Product Vision

#### Vision statement

Our vision is to create a simple and user-friendly flashcard application that allows for effective and organized studying. The application allows students to create, manage, and study their own flashcard sets.

The application will use a JavaFX desktop interface and a MariaDB database to provide persistent storage for user accounts, flashcards, flashcard sets, quizzes, and learning statistics.

#### Project Objectives

- Develop a functional desktop application with an easy-to-use GUI.
- Implement flashcard management for creating, managing, and deleting cards and card sets.
- Implement progress tracking that users can review.
- Provide secure registration and login for users.
- Implement persistent data storage using MariaDB.

#### Future Development

- Separate teacher and student accounts
- Quiz functionality and reviewing progress
- Modifying and deleting cards
- Sharing card sets

---

## 2. Technology Stack & Dependencies

### Technologies Used

*Development*

- Java
- JavaFX
- Maven
- IntelliJ IDEA

*Database*

- MariaDB
- HeidiSQL

*Security*

- Bcrypt for password hashing

*DevOps and Tools*

- Jenkins
- Docker
- GitHub
- Trello

---

## 3. Project Plan and Sprint Structure

The team followed an Agile development approach using Scrum. Work was divided into eight sprints, each lasting two weeks.

Trello was used to organize the product backlog, priorities, and sprint tasks. GitHub was used for version control, and documentation. Sprint reports were used to record the team's work and progress in each sprint.

### Sprint Overview

| Sprint | Main Focus | Goal |
| --- | --- | --- |
| Sprint 1 | Project planning and vision | Define the project vision, and initial plan |
| Sprint 2 | Requirements and database | Database design, and development setup |
| Sprint 3 | UI implementation and CI | Develop the application interface, and automated build and testing |
| Sprint 4 | Docker containerization | Package the application and database using Docker |
| Sprint 5 | UI localization and Kubernetes | Add support for multiple interface languages, and improve localization |
| Sprint 6 | Database localization | Implement multilingual flashcard and flashcard set data storage |
| Sprint 7 | Quality assurance | Perform functional and non-functional testing and evaluate code quality |
| Sprint 8 | Documentation and finalization | Project documentation and prepare final project deliverables |

### Sprint Documentation

The following links point to the sprint reports in the repository: 
- Sprint 1:
- Sprint 2:
- Sprint 3:
- Sprint 4:
- Sprint 5:
- Sprint 6:
- Sprint 7:
- Sprint 8:

---

## 4. Sprint 1 - Project Planning and Vision

Sprint 1 focused on establishing a foundation for the project.

The team worked on the initial project plan and defined the project's vision, objectives, scope, and responsibilities.

Main activities included:
- Defining the problem the application aims to solve
- Identifying the intended users and main project objectives
- Establishing the initial project scope and planned features
- Identifying possible project risks and constraints

Documentation:
Sprint 1 report
Sprint 1 plan
---

## 5. Sprint 2 - Requirements and Database

---

## 6. Sprint 3 - UI Implementation and CI

---

## 7. Sprint 4 – Docker Containerization

---

## 8. Sprint 5 – UI Localization & Kubernetes

---

## 9. Sprint 6 – Database Localization

---

## 10. Sprint 7 - Quality Assurance

---

## 11. Sprint 8 – Documentation & Finalization

---

## 12. Design & Development Methodology

### Architecture

The application's architecture is layered like this:

1. **Screens:** JavaFX based User Interface for the application.
2. **Services:** implement rules, validation, authentication, and ownership checks.
3. **Repositories:** execute database operations through JDBC.
4. **Models:** represent models for users, flashcard sets, and flashcards.
5. **Configuration:** provides database connections and shared application services.

The main interaction flow:

JavaFX screen → service → repository → MariaDB

### Database Design

The database contains three main tables:

- `users`: account details, account types and password hashes.
- `flashcard_sets`: flashcard sets and their data associated with their owners.
- `flashcards`: questions and answers associated with sets.

A user can own multiple sets, and each set can contain multiple cards. Cascading deletion removes dependent records when their parent is deleted.

The database schema is defined in:

`src/main/java/otpproju/flashcard_app_schema.sql`

## Database localization

When creating a flashcard set, select one or more supported content languages: English (`en`), Finnish (`fi`), Korean (`ko`), Arabic (`ar`), and Russian (`ru`). Enter a name and description for each. With one language, the app selects it as the default automatically; with multiple languages, choose a default.

In **Create a Card**, select a set and enter a question and answer in each of its configured languages. In **Study Cards**, sets with multiple languages show a selector with only their supported languages. The app initially selects the interface language if available, or the set default otherwise. Changing the study language changes the card content and study title without changing the interface language. If a requested card translation is missing, the app shows the default question and answer.

The Question and answer are stored in `flashcard_translations`. The set default is recorded in `flashcard_sets.default_language_code`, and set titles and descriptions are stored by language in `flashcard_set_translations`. The translation tables use `utf8mb4`. The app determines reading direction from displayed text, so Arabic content can be read with English menus.

### Design Diagrams

- [Entity-relationship diagram](Diagrams/updated-er.png)
![er diagram image](https://github.com/Sourini/G3-OTP-Project/blob/main/Diagrams/updated-er.png?raw=true)
- [Database schema diagram](Diagrams/dbschema2.png)
![db schema image](https://github.com/Sourini/G3-OTP-Project/blob/main/Diagrams/dbschema2.png?raw=true)
- [Use-case diagram](Diagrams/usecase.png)
![usecase image](https://github.com/Sourini/G3-OTP-Project/blob/main/Diagrams/uu%C3%A4m%C3%A4lkakkone.png?raw=true)

### UI Localization

The application supports five languages, that the user can choose between using the applications language selector. Changing to the selected language dynamically updates the visible interface text. 

| Language | Locale Code | Text Direction |
| --- | --- | --- |
| English | en | left-to-right |
| Russian | ru | left-to-right |
| Korean | ko | left-to-right |
| Arabic | ar | right-to-left |
| Finnish | fi | left-to-right |


#### Current Localization Status 
- Language selector is implemented.
- Available language options are English, Russian, Korean, Arabic and Finnish.
- UI updates when selecting a language.
- Right-to-left support for Arabic (and any other RTL language) has been implemented through the Bidi and MessageFormat libraries.


### Development Process

The team uses Scrum for working on the project. We used Trello to track the product backlog, priorities, and sprint tasks.

GitHub is used for source control and sharing documentation. Jenkins checks the repo for changes and runs automated verification and docker image creation.


### Project Structure

| Directory | Purpose |
|---|---|
| `src/main/java/otpproju/config` | Database configuration and shared services |
| `src/main/java/otpproju/model` | Domain models |
| `src/main/java/otpproju/repository` | Database operations |
| `src/main/java/otpproju/screens` | JavaFX interface |
| `src/main/java/otpproju/service` | Business logic |
| `src/main/resources` | Application resources, including styling and localization files |
| `src/test/java/otpproju` | Automated tests |
| `Documents` | Project documentation and sprint reports |
| `Diagrams` | Design diagrams |
---

## 13. Functional Testing

Testing is done using JUnit and Jacoco through Maven, but also require MariaDB for database integration.
The project is designed to be run with Jenkins for automated tests and docker image builds.
The project also automatically runs tests on github pages each time a new push arrives to main.
[Link to github pages code coverage report](https://sourini.github.io/G3-OTP-Project/)

### Additional steps to setup Jenkins

- maven is called using the name `maven3`
- mariadb credentials should be saved under ID `flashcard-db`
- dockerhub credentials should be saved under ID `dockerhub`
- Required plugins: `HTML Publisher plugin`, `Docker Pipeline`, `Jacoco`
- Jenkins polls the repo every 5 minutes for updates.

### Run tests locally

From the project root directory, run: `mvn test`. This runs the available unit tests for the application.

### Full verification

To build the project and run the tests, use: `mvn clean verify`

The tests cover important functionalities:

- User registration and login
- Password security
- Database operations
- Flashcard creation and management
- User data separation
- Application functionality
- Input validation

### Localization Testing

Localization testing verifies that the application displays the correct
translations when users change the selected language.

Testing should cover:
- Switching between all five supported languages.
- Checking that interface text updates correctly.
- Checking for missing or untranslated strings.
- Verifying that special characters display correctly.
- Testing Russian, Korean, and Arabic character rendering.
- Checking Arabic text alignment and documenting the current RTL limitation.
- Verifying that language selection does not break existing application functionality.

---

## 14. Setup & Execution Instructions

### Prerequisites for running locally

- Java JDK 21+
- Maven
- MariaDB
- Git
- IDE, such as IntelliJ IDEA (optional)

### Run Locally

1. Clone the repository.
2. Set up the MariaDB database using the provided database script located in `src/main/java/otpproju/flashcard_app_schema.sql`.
3. Configure the database connection in the project. Rename the provided .env.example to .env and edit your mariadb credentials in it.
4. Open the project root in console and build the project using Maven: `mvn clean install`
5. Run the JavaFX application: `mvn javafx:run`
6. The application will launch and can be used through the JavaFX interface.

### Additional prerequisites for running the up to date docker image

- Docker
- Xming
- Local Java and MariaDB installations are only needed for running outside Docker.

### Running the docker image

1. Clone the repository
2. Rename the provided .env.example file to .env and edit with your credentials
3. Open the project root in console
4. run the following commands:

```
docker compose pull app
docker compose up -d --no-build
```

5. To stop, run
`docker compose down`

---

## 15. Authors and Course

### Team members:

- Frans Rastas - Backend dev, Testing, Maven, Jenkins, Docker, Documentation, Troubleshooting
- Juli Javanainen - Database creation and development, SQL query writing, DB schema and ER design, Jenkinsfile
- Tuomas Kolari - Database development, Document creation and updation, Docker, Diagrams
- Olivia Toratti - Frontend Development, JavaFX GUI Development, UI Design, Application Testing

### Course Information:
OTP2 - Software Engineering Project (TX00EY27-3013)
Fall semester, 2026
