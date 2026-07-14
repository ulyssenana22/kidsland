KidsLand Theme Park Ticket Booking Application
Week 3

What was added for Week 3:
1. Professional Swing UI improvements.
2. Ride browser screen with ride specifications and images.
3. User criteria selection: ride type, date and customer height.
4. Member login now leads to the ride booking flow.
5. Employee login leads to an employee dashboard.
6. Cart screen with discount calculation.
7. Simulated payment screen.
8. Booking confirmation screen.
9. Database inserts for completed customer transactions.
10. New SQL file with at least four records per table.

How to run:

1. Start MySQL with MAMP.
2. Open phpMyAdmin.
3. Import:
   database/kidsland_week3.sql

4. Open the project in IntelliJ.
5. Make sure mysql-connector-j.jar is added to the project libraries.
6. Run:
   src/app/Main.java

Database connection:
src/dao/DatabaseConnection.java

Current configuration:
URL      = jdbc:mysql://localhost:3306/kidsland?serverTimezone=UTC
USER     = root
PASSWORD = root

Test accounts:

Employee:
admin@kidsland.com
admin123

Member:
paul@example.com
member123

In the ride browser, use:
Date: 2026-07-02
or:
Date: 2026-07-03

If you browse as guest, the application asks for name and email during payment.
Use a new email each time because customer email is unique.
