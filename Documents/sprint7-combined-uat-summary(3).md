# Sprint 7 — Combined User Acceptance Testing Summary

**Project:** Simply Flashcards, OTP2/AD Group 3

## UAT Summary

This summary combines the whole team's individual UAT tests.

We tested the main features of Simply Flashcards: creating an account, signing in and out, creating and studying flashcards, and making sure users could only see their own sets. We also checked language switching, Arabic text display, and whether the app stayed responsive during longer sessions.

All tests are marked as passed in the table, with no recorded failures.




| Case ID | Action | Expected System Response | Pass / Fail | Comment | Tester |
|---|---|---|---|---|---|
| T-01 | Launch the app and try to change the interface language before doing anything else. | Language selection is available before sign-in. | Pass | The result refers to the home screen without identifying it as the login screen. | Tuomas Kolari |
| T-02 | Select Arabic and inspect the displayed text. | Arabic displays correctly from right to left. | Pass | Arabic displayed correctly. | Tuomas Kolari |
| T-03 | Enter special characters in flashcards and inspect how they display. | Special characters display correctly on the cards. | Pass | Tested characters displayed correctly. | Tuomas Kolari |
| T-04 | Create a set with at least 60 flashcards. | One set can hold at least 50 cards. | Pass | The set supported more than 60 cards. | Tuomas Kolari |
| T-05 | Create 40 sets under one account and try to add cards to them. | One account can hold at least 25 sets at once. | Pass | The test account held 50 sets. | Tuomas Kolari |
| T-06 | Create sets, sign out, then sign back in. | Saved sets are still visible after signing back in. | Pass | Saved sets were still visible. | Tuomas Kolari |
| T-07 | Use the app for two hours. | The app does not shut down unexpectedly during the two hours. | Pass | No crash was reported after six hours. | Tuomas Kolari |
| T-08 | Sign in as one user and check for sets owned by a different user. | The other user’s private sets are not visible. | Pass | The other account’s sets were not visible. | Tuomas Kolari |
| T-09 | Switch the interface language 30 times consecutively. | The app does not crash and languages continue to display correctly. | Pass | Languages continued to display normally after repeated switching. | Tuomas Kolari |
| T-10 | Restart the app five times and time startup. | Startup takes no more than 30 seconds. | Pass | Startup under 15 seconds reported; individual timings not listed. | Tuomas Kolari |
| T-11 | Switch languages ten times and time the changes. | Each language change takes no more than 10 seconds. | Pass | Switching under two seconds reported; individual timings not listed. | Tuomas Kolari |
| T-12 | Click "Create cardset". Enter a title and add two cards. Click Save. Open the cardset list. | Cardset editor opens. Cards appear in the editor. Confirmation message is shown. New cardset is visible in the list. | Pass |  | Juli Javanainen |
| T-13 | Open the language menu. Select another language. | List of languages is shown. UI language changes instantly. | Pass |  | Juli Javanainen |
| T-14 | Open the login page. Enter the saved username and wrong password, then click login. | Login form is shown. An error message is shown and user stays on the login page, not logged in. | Pass |  | Juli Javanainen |
| T-15 | Click "Create set". Enter a title for one card. Click "Create". | Cardset editor opens. Card appears in the editor. Cardset is created with no errors. | Pass |  | Juli Javanainen |
| T-16 | Open the login page. Enter saved username and password, click Log in. Click Log out. | Login form is shown. User is logged in. User is logged out and returned to the login page. | Pass |  | Juli Javanainen |
| T-17 | Log in with saved credentials. Open the cardset list. | User is logged in. Previously saved cardsets are shown. | Pass |  | Juli Javanainen |
| T-18 | Open an existing cardset in edit mode. Change a card's text and click Save. | Editor opens with the existing cards. Existing cardset is edited with the changes saved. | Pass |  | Juli Javanainen |
| T-19 | Open a cardset and click Study. Flip the card and go to the next one. | Saved flashcard is shown. Answer is shown, then the next flashcard. | Pass |  | Juli Javanainen |
| T-20 | Click "Create an account". Enter a username, email and password then click "Create account". | Create account page opens. Successful creation message is shown and user is redirected to login page. | Pass |  | Juli Javanainen |
| T-21 | Click "Create set". Leave the title empty and click Save. Open the cardset list. | Cardset editor opens. Error message is shown. No new cardset was added. | Pass |  | Juli Javanainen |
| T-22 | Log into the app. Change the language in the app. Enjoy new language in the app. | login works. language gets changed to the chosen language. enjoyment is had. | Pass |  | Frans Rastas |
| T-23 | Log into the app. Change the language in the app repeatedly. | login works. language changes smoothly and client doesn't break. | Pass |  | Frans Rastas |
| T-24 | Log into the app. go AFK for 3 hours. change language. | login works. nothing should change in the app's functionability. language should work and app should keep functioning correctly. | Pass |  | Frans Rastas |
| T-25 | Click “Create set”. Leave all language checkboxes empty and click Save. Open the cardset list. | The cardset editor opens. An error message is shown. No new cardset has been added. | Pass |  | Olivia Toratti |
| T-26 | Create a set as account A. Sign in as account B and check the dashboard and study selector. | Account A’s set is not available to account B. | Pass  |  | Olivia Toratti |

