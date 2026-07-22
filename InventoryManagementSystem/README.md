# Inventory Management System

Console-based Java project built as part of the Auspify Technologies
Software Development Internship (4-Week Practical Learning Program).

## How to compile and run

```
cd src
javac *.java
java Main
```

## Project structure

- Model class(es) - plain data holders for the records
- Service class - all the CRUD / business logic
- Main.java - console menu and user input handling

## Notes

Data is stored in memory only (ArrayList), so records reset each time
the program is closed. This kept the project focused on the core CRUD
logic and object-oriented design without needing a database setup.
