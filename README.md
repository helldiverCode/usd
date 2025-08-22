## Running with PostgreSQL (Docker Compose)

### Prerequisites
- Docker Desktop running
- Java 17+ and Maven

### Start PostgreSQL
From the project root:
```bash
docker compose up -d
```
This starts PostgreSQL on `localhost:5432` with DB `usd` and credentials `usd`/`usd`.

Check status and logs:
```bash
docker compose ps
docker compose logs -f postgres
```

Stop and remove:
```bash
docker compose down
```

### Spring Boot configuration
`src/main/resources/application.properties` is pre-configured for the local PostgreSQL.

### Run the Spring application
With Maven (dev):
```bash
mvn spring-boot:run
```

Or build a jar and run:
```bash
mvn -DskipTests package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

### Example API calls
- Create account:
```bash
curl -X POST http://localhost:8080/api/account \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","plnAmount":100.00}'
```

- Exchange USD→PLN:
```bash
curl -X POST http://localhost:8080/api/account/1/exchange/usd \
  -H "Content-Type: application/json" \
  -d '{"id":1,"amount":10.00}'
```

- Exchange PLN→USD:
```bash
curl -X POST http://localhost:8080/api/account/1/exchange/pln \
  -H "Content-Type: application/json" \
  -d '{"id":1,"amount":50.00}'
```
