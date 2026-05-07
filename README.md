# VanOpt Assignment

A Spring Boot application that optimises cargo shipment selection for delivery vans using a backtracking algorithm.

## Tech Stack

- Java 25
- Spring Boot 3.5.14
- PostgreSQL
- Flyway
- Maven
## Database Setup

1. Install PostgreSQL
2. Create a database (default: `postgres`)
3. Update `application.properties` if your credentials differ:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=postgres
```
**Request:**
```json
{
  "maxVolume": 15,
  "availableShipments": [
    { "name": "Parcel A", "volume": 5, "revenue": 120 },
    { "name": "Parcel B", "volume": 10, "revenue": 200 },
    { "name": "Parcel C", "volume": 3, "revenue": 80 },
    { "name": "Parcel D", "volume": 8, "revenue": 160 }
  ]
}
```
**Response (200 OK):**
```json
{
  "requestId": "7f985f3a-1121-4c60-9b0e-5f7c5e0950d1",
  "selectedShipments": [
    {
      "volume": 5,
      "revenue": 120,
      "name": "Parcel A"
    },
    {
      "volume": 10,
      "revenue": 200,
      "name": "Parcel B"
    }
  ],
  "totalVolume": 15,
  "totalRevenue": 320,
  "createdAt": "2026-05-07T11:32:41.923712300Z"
}
```
**Request:**
```json
{ "maxVolume": -1, "availableShipments": [] }
```
**Response (200 OK):**
```json
{
  "error": "maxVolume needs to be more than 0"
}
```
## Database Schema

### optimization_request
Stores each optimization run summary.

| Column | Type | Description |
|---|---|---|
| id | UUID | Primary key |
| max_volume | INTEGER | Van capacity |
| total_volume | INTEGER | Total selected volume |
| total_revenue | INTEGER | Total selected revenue |
| created_at | TIMESTAMP | Request timestamp |

### optimization_results
Stores selected shipments per request.

| Column | Type | Description |
|---|---|---|
| id | UUID | Primary key |
| request_id | UUID | Foreign key to optimization_request |
| volume | INTEGER | Shipment volume |
| revenue | INTEGER | Shipment revenue |
| name | VARCHAR | Shipment name |

## Algorithm

The application uses a Backtracking algorithm to solve problem. It explores all possible combinations of shipments and selects the one that maximises total revenue without exceeding maxVolume.