G3 project bug tracker

|   ID             | Description                                        |   Steps to reproduce                                                       | Severity | Status |
|----------------|-----------------------------------------------------------------------------------------|-------------------------|-------------|---------------|
| 1 | long flashcard answer is clipped in the study view | write long flashcard answer          |  low | Fixed
| 2 | arabic card containing english words displays punctuation in the wrong place | write english in arabic localization | medium | Fixed
| 3 | long translated set name gets cut off in the study language view. | write long answer | low | Fixed
| 4 | mashing language changes somehow mixed 2 languages together | mess around with languages and it'll just happen i guess | low? | could not reproduce
| 6 | study screen becomes unusable when opening an empty set | go to study screen without any sets created on the account or delete all sets | medium | Fixed
| 7 | Double-clicking Save creates duplicate flashcards | double click the button | medium | Fixed
| 8 | set saves with a blank title in one of its selected languages | create a multilingual set and leave korean set title blank | high - korean localization implementation was fucked | Fixed
| 9 | sql_CRUD_test.sql fails because it inserts a user without an email, but users.email is NOT NULL | run sql_CRUD_test.sql against a database created from flashcard_app_schema.sql | low | Open |
| 10 | error messages shown in alerts come from the service in English only (e.g. "Invalid email or password") even when the UI language is Finnish, Korean, Russian or Arabic | switch language to Finnish, log in with a wrong password | medium | Open |
| 11 | supported languages are hard coded, so adding a language in one place breaks creating sets | add a new language to I18n supported locales and try to create a multilingual set in it | low | Open |
