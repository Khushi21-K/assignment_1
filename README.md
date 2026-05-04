# Inventory API — Spring Boot + H2

A complete Spring Boot project covering three API assignments using H2 in-memory database. No external database setup required.

---

## Project Structure

```
inventory-api/
├── src/main/java/com/example/inventoryapi/
│   ├── InventoryApiApplication.java       ← Main entry point
│   ├── entity/
│   │   ├── Inventory.java                 ← Q1 Table
│   │   ├── InventoryDetails.java          ← Q1 Table
│   │   ├── Device.java                    ← Q2 Table
│   │   └── Post.java                      ← Q3 Table
│   ├── repository/
│   │   ├── InventoryRepository.java
│   │   ├── DeviceRepository.java
│   │   └── PostRepository.java
│   ├── service/
│   │   ├── InventoryService.java
│   │   ├── DeviceNotificationService.java ← Has @Scheduled
│   │   └── PostService.java               ← Has in-memory cache
│   ├── controller/
│   │   ├── InventoryController.java
│   │   ├── DeviceController.java
│   │   └── PostController.java
│   └── model/
│       └── NotificationPayload.java
├── src/main/resources/
│   ├── application.properties             ← H2 config
│   └── data.sql                           ← Auto-loaded sample data
└── pom.xml                                ← All dependencies
```

---

## How to Run

### Prerequisites
- Java 17 installed
- Maven installed (or use IntelliJ IDEA which bundles Maven)

### Steps

**Option A — IntelliJ IDEA (Recommended)**
1. Open IntelliJ → File → Open → Select the `inventory-api` folder
2. Wait for Maven to download dependencies (bottom progress bar)
3. Open `InventoryApiApplication.java`
4. Click the green ▶ Run button

**Option B — Terminal**
```bash
cd inventory-api
mvn clean install
mvn spring-boot:run
```

App starts at: http://localhost:8080

---

## H2 Database Console

Once the app is running, open your browser and go to:
```
http://localhost:8080/h2-console
```

Fill in:
- JDBC URL: `jdbc:h2:mem:inventorydb`
- Username: `sa`
- Password: (leave blank)

Click Connect — you can see all your tables here visually.

---

## API Endpoints

### Q1 — Get Inventory Details by Date Range
```
GET http://localhost:8080/api/inventory/getInventoryDetails?startDate=2024-01-01&endDate=2024-12-31
```

### Q2 — Trigger Device Config Notification
```
GET http://localhost:8080/api/devices/deviceConfigNotification
```
Note: The scheduler also runs automatically every 30 seconds in the background.

### Q3 — Get Posts (Paginated)
```
GET http://localhost:8080/getPostsUploaded?page=0&size=3
GET http://localhost:8080/getPostsUploaded?page=1&size=3
```

Clear cache:
```
DELETE http://localhost:8080/getPostsUploaded/clearCache
```

---

## Dependencies Used

| Dependency | Purpose |
|---|---|
| spring-boot-starter-web | REST API layer |
| spring-boot-starter-data-jpa | Database ORM |
| h2 | In-memory database, no setup needed |
| lombok | Auto getters/setters |
| spring-boot-starter-validation | Input validation |
| spring-boot-devtools | Auto-restart on save |
