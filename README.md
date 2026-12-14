# Mock Odin Assessment — Inventory Service
Unofficial practice exercise, not affiliated with Mercor. Java 17 / Spring Boot / PostgreSQL / Maven / Docker / GitHub Actions.

## Setup on macOS
Install JDK 17 or 21, Maven, Git and Docker Desktop (or compatible Docker engine with Compose). If using Homebrew: `brew install maven git` (install a JDK separately if needed). Start Docker. Open this folder as a Maven project in IntelliJ IDEA. Set the project SDK to 17 or 21.

From the project directory:
```sh
java -version
mvn -version
docker compose version
git init
git add .
git commit -m "Assessment baseline"
mvn test
docker compose up -d db
mvn spring-boot:run
```
The last commands are expected to encounter defects. Stop a foreground server with Ctrl+C. If port 5432 or 8080 is already occupied, resolve the local conflict before diagnosing the application. The database credentials are disposable local development values only.

To test the complete container stack, stop the local app first, then run `docker compose up --build -d` and inspect `docker compose logs app db`. Cleanup: `docker compose down` (retains database). `docker compose down -v` deletes this exercise's database volume and data; use only for a deliberate clean-room reset.

Read ASSESSMENT.md before making changes. No answer key is included.
