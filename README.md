Bus Service – Bus Booking Application
====================================

This service is part of the Bus Booking microservices system.
It is responsible for managing bus routes, stops, and directions.

------------------------------------
Tech Stack
------------------------------------
- Java 17
- Spring Boot
- Spring Data MongoDB
- MongoDB
- Maven
- SLF4J Logging
- Postman (for testing)

------------------------------------
Service Responsibilities
------------------------------------
- Create bus routes
- Support UP and DOWN routes as separate entries
- Store multiple intermediate stops for a bus
- Search buses between any two stops
- Validate business rules
- Delete bus routes

------------------------------------
Important Design Note
------------------------------------
UP and DOWN routes are treated as separate records.
Even if the bus number is the same, each direction is stored independently.

------------------------------------
Application Configuration
------------------------------------
Port: 8082
MongoDB: mongodb://localhost:27017/busdb

------------------------------------
API Endpoints
------------------------------------

1) Create Bus Route
POST /api/buses

2) Search Buses
GET /api/buses/search?source={source}&destination={destination}

3) Delete Bus Route
DELETE /api/buses/{busId}

------------------------------------
Sample Use Case
------------------------------------
- Create an UP route: Chandbali -> Cuttack
- Create a DOWN route: Cuttack -> Chandbali
- Search buses between intermediate stops (example: Aul -> Cuttack)

------------------------------------
Future Enhancements
------------------------------------
- Booking Service (seat allocation)
- API Gateway
- Authentication (OAuth2 / Keycloak)
- Docker & Docker Compose

------------------------------------
Author
------------------------------------
Sushobhan Panda
Java | Spring Boot | Microservices
