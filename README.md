# Industrial Monitoring + Alert System

Spring Boot application for tracking industrial equipment, storing sensor readings, generating alerts when safe thresholds are breached, and exposing a secured API plus a simple dashboard.

## Stack
- Java 17
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA
- H2 Database
- Thymeleaf dashboard
- JavaMail notification service
- Swagger / OpenAPI
- Postman for API testing
- Docker / Docker Compose

## Modules
- Equipment module
- Sensor reading module
- Alert management module
- Dashboard summary module
- JWT authentication module
- Notification module
- Frontend dashboard module

## Equipment fields
- `equipmentId`
- `equipmentName`
- `equipmentType`
- `location`
- `status`

## Setup
1. Install Java 17 and Maven.
2. Run:

```bash
mvn spring-boot:run
```

## Swagger
- [API Docs](http://localhost:8080/api-docs)
- [Swagger UI](http://localhost:8080/swagger-ui.html)
- [H2 Console](http://localhost:8080/h2-console)
- [Dashboard](http://localhost:8080/dashboard)

## Default login
Seeded users:
- `admin / admin123`
- `operator / operator123`

Get a JWT token:

`POST /api/auth/login`

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Use the returned token in secured API calls:

```text
Authorization: Bearer <your-token>
```

## Main APIs

### Create equipment
`POST /api/equipment`

```json
{
  "equipmentId": "PUMP-404",
  "equipmentName": "Pump-404",
  "equipmentType": "Pump",
  "location": "Plant 3 - Section A",
  "status": "ACTIVE"
}
```

### Get all equipment
`GET /api/equipment`

### Update equipment status
`PATCH /api/equipment/PUMP-404/status`

```json
{
  "status": "MAINTENANCE"
}
```

### Add sensor reading
`POST /api/readings`

```json
{
  "equipmentId": "PUMP-101",
  "metricName": "temperature",
  "metricValue": 118.5,
  "unit": "C"
}
```

### Get readings for equipment
`GET /api/readings/equipment/PUMP-101`

### Get alerts
`GET /api/alerts`

### Get only open alerts
`GET /api/alerts?status=OPEN`

### Acknowledge alert
`PATCH /api/alerts/1/acknowledge`

### Resolve alert
`PATCH /api/alerts/1/resolve`

### Dashboard summary
`GET /api/dashboard/summary`

## Secured API note
After enabling Spring Security, all `/api/**` endpoints except `/api/auth/login` require a JWT token.

Swagger can still be opened without login, but API calls must include the `Authorization` header manually or be tested with Postman.

## Database notes
This project now uses an in-memory H2 database, so no MySQL installation or password is required.

H2 console settings:
- JDBC URL: `jdbc:h2:mem:industrial_monitoring_db`
- Username: `sa`
- Password: leave blank

## Notifications
The application includes an email notification service for alerts.

Default behavior:
- email sending is disabled
- alert notifications are logged to the console

To enable email notifications, update [application.properties](C:\Users\rbeth\Desktop\ammulu\proj1\src\main\resources\application.properties):

```properties
app.notifications.email-enabled=true
spring.mail.host=smtp.your-provider.com
spring.mail.port=587
spring.mail.username=your-email
spring.mail.password=your-password
app.notifications.from-address=your-email
```

SMS support is not wired to a provider yet, but the notification service is structured so you can add Twilio or another SMS gateway next.

## Default threshold rules
Defined in [SensorReadingService.java](C:\Users\rbeth\Desktop\ammulu\proj1\src\main\java\com\example\industrialmonitoring\service\SensorReadingService.java):
- `temperature > 100`
- `pressure > 80`
- `vibration > 60`
- `humidity > 75`

If a reading crosses the threshold, the system creates an alert automatically.

## Seeded equipment
- Pump-101
- Boiler-202
- Compressor-303

## Next improvements
- SMS provider integration
- Switch back to MySQL or PostgreSQL for production use
- Role-based authorization per API
- Charts and live websockets in the dashboard

## Docker
Build and run with Docker:

```bash
docker compose up --build
```
