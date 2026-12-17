# Vehicle Service Booking System
Final Practical Exam – Fall 2026, Section C
Robert Morada

JavaFX 25 + JDBC + MySQL. Eclipse Java project (no Maven/Gradle).

## Setup
1. Open MySQL Workbench and run `src/database/vehicle_service_db.sql`.
   - Note: the script drops and recreates the `service_booking` table,
     so running it again deletes any saved bookings.
2. Database login:
   - `DatabaseConfig.java` is not in this repository on purpose
     (it holds the MySQL password and is listed in `.gitignore`).
   - Copy `src/rm/vehicleservice/dao/DatabaseConfig_example.java`
     and name the copy `DatabaseConfig.java` (same folder).
   - In the copy, change the class name to `DatabaseConfig`
     and enter your MySQL user and password.
3. In Eclipse: Project > Properties > Java Build Path > Libraries
   - Modulepath: add all JARs from `javafx-sdk-25/lib`
   - Classpath: add the MySQL Connector/J JAR
4. Make sure JDK 25 is selected and compiler compliance is 25.

## Run
Right-click `rm.vehicleservice.Main` > Run As > Java Application.