# Banking and Financial Management System

Clean-start academic/placement project scaffold for Java 21, Spring Boot, MySQL 8, React + Vite.

## Modules
- `backend/auth-service` — registration, login, BCrypt password hashing, JWT issuance
- `backend/customer-service` — customer profile and beneficiaries
- `backend/account-service` — account creation, balance, deposit and withdrawal
- `backend/transaction-service` — transaction history/query API
- `backend/fund-transfer-service` — transfer orchestration API (production ledger hardening required)
- `backend/notification-service` — notification API
- `backend/api-gateway` — Spring Cloud Gateway routes
- `frontend` — React UI
- `database` — six schema scripts and sample data
- `postman` — API collection

## Requirements
Java 21, Maven 3.9+, MySQL 8, Node.js 20+, npm.

## First-time setup
1. Start MySQL 8.
2. Run `database/00_create_databases.sql` in MySQL Workbench.
3. Run `database/01_auth_db.sql` through `database/06_notification_db.sql` in order.
4. Set environment variables in Windows PowerShell (use your own strong values):
   ```powershell
   $env:DB_PASSWORD='YOUR_MYSQL_PASSWORD'
   $env:JWT_SECRET='YOUR_BASE64_32_BYTE_SECRET'
   ```
   Keep the same JWT_SECRET for all services. Never commit real secrets.
5. Build backend: `cd backend` then `mvn clean package -DskipTests`.
6. Start services in separate terminals using `mvn -pl auth-service spring-boot:run` etc. Start auth first, then the other services, then gateway.
7. Start frontend: `cd frontend`, `npm install`, `npm run dev`.

## Ports
| Service | Port |
|---|---:|
| API Gateway | 8080 |
| Auth | 8087 |
| Customer | 8088 |
| Account | 8089 |
| Transaction | 8090 |
| Fund Transfer | 8091 |
| Notification | 8092 |

## Test sequence
1. `POST http://localhost:8087/api/auth/register` with `{ "email":"demo@example.com", "password":"DemoPass@123", "fullName":"Demo User" }`.
2. `POST http://localhost:8087/api/auth/login` with email/password; copy `token` from response.
3. Use `Authorization: Bearer <token>` for protected service endpoints.
4. Create account: `POST http://localhost:8089/api/accounts` body `{ "accountType":"SAVINGS" }`.
5. Deposit/withdraw using the returned account id.

## Important engineering note
This is a runnable learning/placement baseline, not a production banking core. Before any real-money use, implement a double-entry ledger, database-backed idempotency keys, transactional outbox, distributed transaction strategy, rate limiting, audit retention, secrets management, threat modelling, penetration testing, compliance controls and independent security review. The transfer service is deliberately identified as an orchestration baseline and must not be connected to real funds.
