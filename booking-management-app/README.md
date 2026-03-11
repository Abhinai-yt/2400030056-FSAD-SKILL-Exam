# Booking Management Application

A Spring Boot application for managing bookings with JPA and MySQL database.

## Project Details

- **Package Structure**: `com.klef.fsad.exam`
- **Database Name**: `fsadexam`
- **Server Port**: 8080
- **Base URL**: `http://localhost:8080/api/bookings`

## Project Structure

```
booking-management-app/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── klef/
│       │           └── fsad/
│       │               └── exam/
│       │                   ├── BookingManagementApplication.java
│       │                   ├── model/
│       │                   │   └── Booking.java
│       │                   ├── repository/
│       │                   │   └── BookingRepository.java
│       │                   ├── service/
│       │                   │   └── BookingService.java
│       │                   └── controller/
│       │                       └── BookingController.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

## Entity Class: Booking

The Booking entity includes the following attributes:
- **bookingId** (Long) - Primary Key, manually provided, NOT NULL
- **name** (String) - Required
- **date** (LocalDate) - Required
- **status** (String) - Required
- **email** (String) - Optional
- **phone** (String) - Optional
- **description** (String) - Optional

## Prerequisites

1. **Java 17** or higher
2. **Maven 3.6+**
3. **MySQL 8.0+**
4. **Postman** (for API testing)

## Database Setup

1. Install and start MySQL server
2. Create the database:

```sql
CREATE DATABASE fsadexam;
```

3. Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

## Running the Application

1. Navigate to the project directory:
```bash
cd booking-management-app
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/booking-management-app-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Endpoints

### 1. POST - Add Booking
- **URL**: `http://localhost:8080/api/bookings`
- **Method**: POST
- **Content-Type**: application/json

**Request Body Example**:
```json
{
  "bookingId": 101,
  "name": "John Doe",
  "date": "2024-12-25",
  "status": "Confirmed",
  "email": "john.doe@example.com",
  "phone": "+1234567890",
  "description": "Conference room booking"
}
```

**Success Response** (201 Created):
```json
{
  "message": "Booking added successfully",
  "booking": {
    "bookingId": 101,
    "name": "John Doe",
    "date": "2024-12-25",
    "status": "Confirmed",
    "email": "john.doe@example.com",
    "phone": "+1234567890",
    "description": "Conference room booking"
  }
}
```

### 2. DELETE - Delete Booking
- **URL**: `http://localhost:8080/api/bookings/{id}`
- **Method**: DELETE

**Example**: `http://localhost:8080/api/bookings/101`

**Success Response** (200 OK):
```json
{
  "message": "Booking with ID 101 deleted successfully"
}
```

**Error Response** (404 Not Found):
```json
{
  "error": "Booking with ID 101 not found"
}
```

### Additional Helper Endpoints

#### GET All Bookings
- **URL**: `http://localhost:8080/api/bookings`
- **Method**: GET

#### GET Booking by ID
- **URL**: `http://localhost:8080/api/bookings/{id}`
- **Method**: GET

## Testing with Postman

### 1. Add a Booking (POST Request)

1. Open Postman
2. Create a new request
3. Set method to **POST**
4. Enter URL: `http://localhost:8080/api/bookings`
5. Go to **Headers** tab:
   - Key: `Content-Type`
   - Value: `application/json`
6. Go to **Body** tab:
   - Select **raw**
   - Select **JSON** from dropdown
   - Enter the JSON data:
   ```json
   {
     "bookingId": 101,
     "name": "John Doe",
     "date": "2024-12-25",
     "status": "Confirmed",
     "email": "john.doe@example.com",
     "phone": "+1234567890",
     "description": "Conference room booking"
   }
   ```
7. Click **Send**
8. Verify the response status is 201 Created

### 2. Add More Bookings (Test Data)

Add more bookings with different IDs:

```json
{
  "bookingId": 102,
  "name": "Jane Smith",
  "date": "2024-12-26",
  "status": "Pending",
  "email": "jane.smith@example.com",
  "phone": "+1987654321",
  "description": "Meeting room booking"
}
```

```json
{
  "bookingId": 103,
  "name": "Bob Johnson",
  "date": "2024-12-27",
  "status": "Cancelled",
  "email": "bob.johnson@example.com",
  "phone": "+1122334455",
  "description": "Event hall booking"
}
```

### 3. Get All Bookings (GET Request)

1. Create a new request
2. Set method to **GET**
3. Enter URL: `http://localhost:8080/api/bookings`
4. Click **Send**
5. Verify all bookings are returned

### 4. Delete a Booking (DELETE Request)

1. Create a new request
2. Set method to **DELETE**
3. Enter URL: `http://localhost:8080/api/bookings/101`
4. Click **Send**
5. Verify the response status is 200 OK
6. Verify the success message

### 5. Verify Deletion

1. Try to GET the deleted booking: `http://localhost:8080/api/bookings/101`
2. Verify you receive a 404 Not Found error

## Error Scenarios to Test

### 1. Duplicate Booking ID
Try to add a booking with an existing ID:
```json
{
  "bookingId": 102,
  "name": "Test User",
  "date": "2024-12-28",
  "status": "Confirmed"
}
```
Expected: 400 Bad Request with error message

### 2. Null Booking ID
Try to add a booking without bookingId:
```json
{
  "name": "Test User",
  "date": "2024-12-28",
  "status": "Confirmed"
}
```
Expected: 400 Bad Request with error message

### 3. Delete Non-existent Booking
Try to delete a booking that doesn't exist:
`DELETE http://localhost:8080/api/bookings/999`
Expected: 404 Not Found

## Database Verification

You can verify the operations directly in MySQL:

```sql
USE fsadexam;

-- View all bookings
SELECT * FROM bookings;

-- View specific booking
SELECT * FROM bookings WHERE booking_id = 101;

-- Count bookings
SELECT COUNT(*) FROM bookings;
```

## Important Notes

1. **Booking ID is mandatory** - You must provide a bookingId when creating a booking
2. **Booking ID must be unique** - Cannot create two bookings with the same ID
3. **Hibernate auto-creates tables** - The application will automatically create the `bookings` table on first run
4. **Date format** - Use ISO 8601 format: `YYYY-MM-DD`

## Troubleshooting

### Application won't start
- Verify MySQL is running
- Check database credentials in `application.properties`
- Ensure port 8080 is not in use

### Cannot connect to database
- Verify database `fsadexam` exists
- Check MySQL username and password
- Ensure MySQL is accessible on localhost:3306

### Postman requests failing
- Verify application is running
- Check the URL is correct
- Ensure Content-Type header is set for POST requests
- Verify JSON format is correct

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- Spring Web
- MySQL 8.0+
- Maven
- Java 17

## Author

FSAD Exam Project
Package: com.klef.fsad.exam
