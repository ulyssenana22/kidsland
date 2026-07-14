KidsLand Theme Park Ticket Booking Application
Week 2 Deliverable

This project contains:
1. Java model classes based on the Week 1 class list.
2. MySQL database creation script with tables, relationships and sample records.
3. A Swing login screen connected to the MySQL database through JDBC.

How to run:

1. Create the database
   Open MySQL Workbench or your MySQL terminal and run:
   database/kidsland_week2.sql

2. Add MySQL Connector/J to your Java project
   Download mysql-connector-j and add the .jar file to your project libraries.

3. Edit database credentials if needed
   Open:
   src/dao/DatabaseConnection.java

   Default values:
   URL      = jdbc:mysql://localhost:3306/kidsland?serverTimezone=UTC
   USER     = root
   PASSWORD = ""

4. Run the application
   Run:
   src/app/Main.java

Test accounts:

Employee login:
email: admin@kidsland.com
password: admin123

Member login:
email: paul@example.com
password: member123

Important:
Passwords in the database are stored as SHA-256 hashes for this school project.
