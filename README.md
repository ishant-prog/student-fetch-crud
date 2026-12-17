# Student Fetch CRUD

Spring Boot 3.5.8, Java 17, MySQL, Spring Data JPA and vanilla HTML/CSS/JavaScript. Extends the previous validation project with a dynamic browser interface.

## Run locally
1. Install Java 17 (or compatible JDK), Maven and MySQL Server. Create the database using `CREATE DATABASE IF NOT EXISTS student_db;` in MySQL Workbench. This uses the same database as the previous project; use a separate database via DB_URL if desired.
2. Open this folder in IntelliJ IDEA and load Maven dependencies.
3. In PowerShell, set `$env:DB_USERNAME="root"` and `$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"` (replace with your local credentials). Never commit credentials.
4. Run `mvn spring-boot:run` in that terminal, or configure the same environment variables in IntelliJ's run configuration and run StudentApplication.
5. Open http://localhost:8080/ (do not open index.html directly). Stop other apps using port 8080 first.

## Implementation
- HTML form and table in `src/main/resources/static/index.html`.
- `app.js`: loadItems() GET, addItem() POST, deleteItem() DELETE, all via Fetch. After mutations, reload records and update DOM safely with textContent, without page reload. Errors are displayed in the feedback region.
- Existing JPA entity, repository, REST controller and global validation/error handling retained. PUT is available via API, not exposed in the UI.
- `mvn test` runs the inherited repository and controller tests. Postman collection included for API testing.

## Manual browser checks
1. Open the page; confirm records load or empty state appears.
2. Add a valid record (name, email, course); confirm row appears and success feedback is shown.
3. Delete that record and confirm; verify row disappears.
4. Enter whitespace for name/course to trigger server validation; verify error feedback and no new row. Invalid email is also blocked by browser validation.
5. Stop server, click Refresh; verify network error feedback. Restart and refresh.

## GitHub
Create an empty repository named student-fetch-crud (no README/license/gitignore). In the project root:
```sh
git init
git add .
git status
git commit -m "Build dynamic CRUD frontend using Fetch API"
git branch -M main
git remote add origin https://github.com/ishant-prog/student-fetch-crud.git
git push -u origin main
```
Check staged files for credentials before committing. JavaScript syntax checked; Maven and live browser/database tests not run in the creation environment.
