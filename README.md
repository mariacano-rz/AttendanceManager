# Attendance Manager

A desktop application developed in Java to manage employee check-in and check-out records using a JavaFX graphical interface and a MySQL database.

## Technologies

* Java 17
* JavaFX 21
* Maven
* MySQL
* JUnit 5

## Features

* Employee check-in registration
* Employee check-out registration
* Prevention of duplicate check-ins
* Prevention of check-outs without an active check-in
* Data persistence using MySQL
* Unit testing with JUnit 5

## Database Setup

Run the `database.sql` script to create the required database and table.

## Configuration

Update the database credentials in:

`DatabaseConnection.java`

```java
private static final String USER = "your_user";
private static final String PASSWORD = "your_password";
```

## Run the Application

```bash
mvn javafx:run
```

## Tests

Run the JUnit tests from Eclipse or using Maven.

## Author

María Cano Rodríguez
