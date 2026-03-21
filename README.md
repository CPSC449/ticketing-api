# Event Ticketing System API

**CPSC 449 — Web Backend Engineering**
California State University, Fullerton

---
## Team Members

* Maans Zellman — CWID: 848759148
* Max Linghag Ahlgren — CWID: 808955363

---

##  Project Overview

This project is a RESTful backend API for an **Event Ticketing System**, similar to platforms like Ticketmaster or Eventbrite.

The system allows:

* Organizers to create and manage events
* Events to be hosted at venues
* Events to offer multiple ticket types (VIP, General, etc.)
* Attendees to register and book tickets
* The system to track bookings, ticket inventory, and revenue

The application follows a **3-layer architecture**:

* **Controller** → Handles HTTP requests/responses
* **Service** → Contains business logic and validation
* **Repository** → Handles database operations using JPA

---

## Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Lombok

---

## Project Structure

```
controller/   → REST API endpoints  
service/      → Business logic  
repository/   → Database access  
model/        → JPA entities  
dto/          → Data Transfer Objects  
```

---

## Entities

The system includes the following entities:

* Organizer
* Venue
* Event
* TicketType
* Attendee
* Booking

### Relationships

* Organizer → Event (**One-to-Many**)
* Venue → Event (**One-to-Many**)
* Event → TicketType (**One-to-Many**)
* Attendee ↔ TicketType (**Many-to-Many via Booking**)

---

## API Endpoints

### Organizer

* `POST /api/organizers` → Create organizer

---

### Venue

* `POST /api/venues` → Create venue

---

### Event

* `POST /api/events` → Create event (includes ticket types)
* `GET /api/events` → Get all upcoming events
* `GET /api/events/{id}` → Get event details (includes ticket types)
* `GET /api/events/{id}/revenue` → Get total confirmed revenue

---

### Attendee

* `POST /api/attendees` → Register attendee

---

### Booking

* `POST /api/bookings` → Book a ticket
* `PUT /api/bookings/{id}/cancel` → Cancel booking
* `GET /api/attendees/{id}/bookings` → Get attendee bookings

---

## Business Logic

### Booking a Ticket

* Ticket must exist and have available quantity
* Attendee cannot book the same ticket type twice
* Ticket quantity is decremented by 1
* Booking reference is auto-generated
* Payment status is set to **CONFIRMED**
* Entire operation is wrapped in a transaction

---

### Cancelling a Booking

* Booking must exist and not already cancelled
* Payment status is updated to **CANCELLED**
* Ticket quantity is incremented back by 1
* Transaction ensures consistency

---

### Revenue Calculation

* Sums ticket prices from all **CONFIRMED bookings**
* Implemented using a custom `@Query` in the Repository layer
* Returns a `RevenueDTO` containing:

    * Event title
    * Total revenue

---

## Example Requests & Responses

### Create Event

**POST /api/events**

**Request:**

```json
{
  "title": "Concert Night",
  "description": "Live music event",
  "eventDate": "2026-04-01T20:00:00",
  "status": "UPCOMING",
  "organizerId": 1,
  "venueId": 1,
  "ticketTypes": [
    {
      "name": "VIP",
      "price": 150.0,
      "quantityAvailable": 50
    },
    {
      "name": "General Admission",
      "price": 50.0,
      "quantityAvailable": 200
    }
  ]
}
```

---

### Get Revenue

**GET /api/events/{id}/revenue**

**Response:**

```json
{
  "eventTitle": "Concert Night",
  "totalRevenue": 150.00
}
```

---

## Testing

All endpoints were tested using **Postman**.

**Add screenshots here:**

* Create Organizer
  ![](src/main/resources/static/createOrganizer.png)

* Create Venue
  ![](src/main/resources/static/createVenue.png)

* Create Event
  ![](src/main/resources/static/createEvent.png)

* Get Upcoming Events
  ![](src/main/resources/static/getUpcomingEvents.png)

* Get Event By Id
  ![](src/main/resources/static/getEventById.png)

* Register Attendee
  ![](src/main/resources/static/registerAttendee.png)

* Book Ticket
  ![](src/main/resources/static/createBooking.png)

* Cancel Booking
  ![](src/main/resources/static/cancelBooking.png)

* Revenue Endpoint
  ![](src/main/resources/static/getRevenueById.png)

* Get Booking By Attendee
  ![](src/main/resources/static/getBookingsByAttendee.png)


---

## Demo Video

Unlisted YouTube link: *(https://youtu.be/X8Azb07XeM4)*

---

## Notes

* Authentication and authorization are not implemented (per project requirements)
* All API responses use DTOs (no entities returned directly)
* Business logic is implemented strictly in the Service layer
* Transactions are used for all write operations

---

## How to Run

1. Clone the repository:

```
git clone https://github.com/CPSC449/ticketing-api.git
```

2. Configure `application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/ticketing_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Run the application:

```
mvn spring-boot:run
```

4. Server runs on:

```
http://localhost:8080
```

---