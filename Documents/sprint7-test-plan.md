# Sprint 7 Test Plan — Simply Flashcards

## Objective

Verify that users can sign in, create and study flashcards, and retrieve saved sets without seeing another user's private sets. Verify that interface and study languages can be selected independently, that localized text is readable, and that the app meets the Sprint 6 startup, language-switching, and stability criteria.

## Resources

- Two test accounts, one empty set, and one multilingual set with Finnish and Arabic cards. Use sample data such as “Mikä on bamse?” and “ما معنى Java 21؟”.
- Sprint 6 acceptance criteria and [Tuomas's UAT record](https://github.com/Sourini/G3-OTP-Project/blob/0063f2cd36fe8e0e19f1cd619b03bed2a7be47b3/Documents/s7testtablet.odt)
- Maven, JUnit and JaCoCo for automated verification; Jenkins and SonarQube for build and code quality evidence; the Sprint 7 bug register for confirmed defects.

## Test Environment

Use Java 21, JavaFX, and a MariaDB test database initialized with the repository schema. For a container run, use Docker Desktop and Xming.

## Specific Test Tasks and Available Results

| ID | Type | Steps and expected result | Actual result / status |
|---|---|---|---|
| F1 | Functional — sign-in | Sign in with valid credentials, sign out, then try an incorrect password. The first attempt opens the dashboard; the second leaves the user signed out. | Works as intended |
| F2 | Functional — study and persistence | Create a set and add a card. Study it, reveal the answer, then sign out and back in. Reopen the set and verify the card and answer. | Works as intended |
| F3 | Functional — account separation | Create a set as account A. Sign in as account B and check the dashboard and study selector. Account A's set must not be available to B. | Works as intended |
| F4 | Functional — study language | With English menus, open a Finnish/Arabic set. Switch study language and check both sides of the card. The content changes and the menus stay in English. | Works as intended |
| N1 | Non-functional — localization and usability | On launch, select Arabic before sign-in. Check translated login text and RTL layout. Study Arabic and Finnish sample cards and check character rendering. | Works as intended |
| N2 | Non-functional — reliability and performance | Switch language 30 times consecutively, use the app for two hours, time five startups and ten language changes. Expect no crash, startups under 30 seconds, and switches under 10 seconds. | Everything works as intended |
| N3 | Non-functional — build and code quality | Run `mvn clean verify` against the test database or review the Jenkins run for the same commit. Record JUnit totals, JaCoCo coverage, and SonarQube grades. | all working |
