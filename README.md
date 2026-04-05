# 🌊 Ocean Explorer Kata

This project simulates a probe exploring the ocean floor on a 2D grid. The probe starts at a given position and direction, receives a sequence of commands, and moves accordingly while avoiding obstacles and staying within bounds.

The goal wasn’t just to make it work, but to design it in a clean, structured way that’s easy to understand and extend.

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot
- Spring Web
- Spring Validation
- Swagger (SpringDoc OpenAPI)
- JUnit 5 & Mockito

---

## 📌 What the system does

The probe operates on a grid defined by width and height. You give it:

- a starting position
- a direction
- a sequence of commands

Supported commands:

- `F` → Move forward
- `B` → Move backward
- `L` → Turn left
- `R` → Turn right

While executing commands, the system makes sure:

- the probe doesn’t go out of bounds
- obstacles are not crossed
- execution stops safely if needed
- all visited positions are tracked

---

## 🧠 How I approached the design

I tried to keep things simple but structured.

### 1. Keep core logic in the domain

The main logic lives inside:

- `Probe` → handles movement and execution
- `Grid` → knows boundaries and obstacles
- `Position` → represents coordinates

This keeps business logic independent of frameworks.

---

### 2. Clear separation of responsibilities

| Layer             | What it does                 |
| ----------------- | ---------------------------- |
| Controller        | Handles API requests         |
| Service           | Coordinates actions          |
| Domain            | Contains actual logic        |
| DTOs              | Used for API input/output    |
| Exception Handler | Converts errors to responses |

---

### 3. Handling failures thoughtfully

Not everything is treated as an error.

- Hitting an obstacle or boundary → **normal behavior**
- Invalid input or missing probe → **actual error**

So instead of throwing errors for everything, I return meaningful responses like:

```json
{
  "status": "STOPPED",
  "blockedAt": { "x": 0, "y": 2 }
}
```

---

## 📡 API Endpoints

### 1. Create a probe

```http
POST /probes
```

```json
{
  "start": { "x": 5, "y": 5 },
  "grid": {
    "width": 10,
    "height": 10,
    "obstacles": []
  },
  "direction": "NORTH"
}
```

---

### 2. Execute commands

```http
POST /probes/{id}/commands
```

```json
{
  "commands": "FFRFF"
}
```

Response example:

```json
{
  "finalPosition": { "x": 7, "y": 7 },
  "direction": "EAST",
  "status": "SUCCESS",
  "stepsProcessed": 5,
  "blockedAt": null
}
```

---

### 3. Get summary

```http
GET /probes/{id}/summary
```

```json
{
  "finalPosition": { "x": 7, "y": 7 },
  "direction": "EAST",
  "visited": [
    { "x": 5, "y": 5 },
    { "x": 5, "y": 6 },
    { "x": 5, "y": 7 },
    { "x": 6, "y": 7 },
    { "x": 7, "y": 7 }
  ]
}
```

---

## ⚠️ Error handling

If something actually goes wrong (like an invalid command), the API responds clearly:

```json
{
  "error": "Invalid Command",
  "message": "Invalid command character: 'X'"
}
```

---

## 🧪 Testing

I’ve added unit tests for:

- movement logic
- obstacle and boundary handling
- service layer behavior
- controller endpoints

Used:

- JUnit 5
- Mockito
- MockMvc

---

## ▶️ How to run

```bash
git clone <your-repo-url>
cd ocean-explorer
mvn spring-boot:run
```

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🧩 Design choices (quick summary)

- Kept domain logic independent of Spring
- Used exceptions only where they make sense
- Treated obstacle/boundary as controlled outcomes, not failures
- Separated DTOs from domain models for clarity
- Used in-memory storage to keep things simple

---

## 📈 What could be improved

If I had more time, I’d add:

- database persistence
- support for multiple probes running concurrently
- better logging/monitoring
- Docker setup

---

## 👨‍💻 Author

Rohan

---

## 💭 Final note

The focus of this project was not just to make it work, but to keep the design clean, predictable, and easy to reason about.
