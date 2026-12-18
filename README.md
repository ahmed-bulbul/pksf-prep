# PKSF Partner Disbursement & Impact Portal

Full-stack DSS module implementing the practical assessment. The workspace contains a Spring Boot 3 / Java 17 REST API, an Angular 18 dashboard, and PostgreSQL schema and seed scripts.

## Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 20+ and npm
- PostgreSQL 14+

## Database setup

Create the database and load the provided scripts:

```bash
createdb pksf_dss_db
psql -d pksf_dss_db -f database/schema.sql
psql -d pksf_dss_db -f database/data.sql
```

The API defaults to `jdbc:postgresql://localhost:5432/pksf_dss_db`, username `bulbulahmed`, and the current local user's PostgreSQL socket password (empty by default). Override with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables. The same schema and sample data are also available as Spring Boot Flyway migrations, which run automatically when the API starts against an empty database. Hibernate validates the resulting schema.

To initialize manually, run the two `psql` commands above before starting the API. If you already ran the Flyway migrations, do not run `database/schema.sql` again.

## Run

```bash
cd backend
mvn spring-boot:run
```

In another terminal:

```bash
cd frontend
npm install
npm start
```

Open http://localhost:4200. The API allows that Angular development origin. Run backend unit tests with `cd backend && mvn test`; build the frontend with `cd frontend && npm run build`.

## Swagger / OpenAPI

With the backend running, open [Swagger UI](http://localhost:8080/swagger-ui/index.html). The generated OpenAPI JSON is available at `http://localhost:8080/v3/api-docs`.

## API

| Method | Endpoint | Notes |
|---|---|---|
| GET | `/api/partners` | Active partners for report form |
| GET | `/api/reports?page=0&size=10&sort=createdAt,desc` | Paginated reports; optional `division`, `status`, `sector`, `fiscalYear`, `search` filters |
| POST | `/api/reports` | Create a DRAFT report; JSON fields: `partnerId`, `fiscalYear`, `sector`, `beneficiariesCount`, `amountBdt` |
| PATCH | `/api/reports/{id}/status` | Body `{ "status": "SUBMITTED" }`, `{ "status": "APPROVED" }`, or `{ "status": "REJECTED", "remarks": "..." }` |
| GET | `/api/reports/summary` | Approved totals and beneficiaries grouped by division |

Report transitions are DRAFT → SUBMITTED and SUBMITTED → APPROVED or REJECTED. Invalid transitions return 409, missing rejection remarks and validation errors return 400, and nonexistent report IDs return 404. Financial values use `NUMERIC(15,2)` / Java `BigDecimal`.

## Design notes

- SQL is delivered as executable scripts under `database/` and as Flyway migrations under `backend/src/main/resources/db/migration/`. Flyway initializes a fresh database automatically.
- Report list filters use JPA Specifications. Search is case-insensitive against partner name and code.
- The dashboard uses zero-based pages, submits list filters to the server, debounces search by 300 ms, and refreshes both report data and summaries after workflow changes.
- The summary card period label is a presentation default. Summary totals include all approved reports, independent of the selected table filters.
