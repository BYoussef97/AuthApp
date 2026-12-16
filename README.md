# AuthApp

Lab work (TP) for the Mobile Development course.

A simple Android app written in Java with authentication: register, login and logout.

## How it works

- The user creates an account with an email and a password (at least 8 characters).
- Accounts are saved in a local SQLite database.
- The password is not stored in plain text, only a salt and a hash (PBKDF2).
- The session stays open until the user logs out (SharedPreferences).

## Main files

- `DatabaseHelper.java`: creates the database, registers users and checks the login
- `LoginActivity.java`: login screen
- `RegisterActivity.java`: registration screen
- `HomeActivity.java`: home screen and logout

## Run the project

Open the project in Android Studio, wait for the Gradle sync, then run it on an emulator or a phone.

## Limitations

The database is local, so an account created on one phone does not exist on another.
