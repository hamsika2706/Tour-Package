TourPackageCatalogSystem

How to import and run in Eclipse (or any IDE supporting Maven webapps):

1. Ensure you have MySQL running and create a database called `tour_db`:
   CREATE DATABASE tour_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

2. Update database credentials in `src/main/resources/hibernate.cfg.xml` (username/password).
3. Import the project into Eclipse: File -> Import -> Existing Maven Projects -> select the project directory.
4. Build and run on a servlet container supporting Jakarta EE 9+ (Tomcat 10+). Start the server.
   The app will automatically create/update the `tour_packages` table (hibernate.hbm2ddl.auto=update).
5. URL: http://localhost:8080/TourPackageCatalogSystem/packages

Notes:
- Shortlist is stored in the HTTP session as a List<Long> of package IDs.
- No database schema changes are necessary for shortlist/compare.
- For production, change hbm2ddl.auto to 'validate' or 'none' and secure DB credentials.
"# Tour-Package" 
