# Quick Start Guide - Booking Management Application

## Step-by-Step Setup and Testing

### Step 1: Database Setup (5 minutes)

1. Start MySQL server
2. Open MySQL command line or MySQL Workbench
3. Execute:
```sql
CREATE DATABASE fsadexam;
```

### Step 2: Configure Database Connection

1. Open `src/main/resources/application.properties`
2. Update MySQL credentials if needed:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### Step 3: Run the Application

**Option A: Using Maven**
```bash
cd booking-management-app
mvn clean install
mvn spring-boot:run
```

**Option B: Using IDE**
1. Import project as Maven project
2. Run `BookingManagementApplication.java`

Wait for: `Booking Management Application Started Successfully!`

### Step 4: Test with Postman

#### Import Postman Collection (Recommended)
1. Open Postman
2. Click **Import**
3. Select `Booking_Management_API.postman_collection.json`
4. All test requests are ready to use!

#### Or Test Manually:

**Test 1: Add First Booking**
```
Method: POST
URL: http://localhost:8080/api/bookings
Headers: Content-Type: application/json
Body:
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
Expected: Status 201 Created

**Test 2: Add Second Booking**
```
Method: POST
URL: http://localhost:8080/api/bookings
Body:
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
Expected: Status 201 Created

**Test 3: View All Bookings**
```
Method: GET
URL: http://localhost:8080/api/bookings
```
Expected: Array with 2 bookings

**Test 4: Delete First Booking**
```
Method: DELETE
URL: http://localhost:8080/api/bookings/101
```
Expected: Status 200 OK with success message

**Test 5: Verify Deletion**
```
Method: GET
URL: http://localhost:8080/api/bookings/101
```
Expected: Status 404 Not Found

### Step 5: Verify in Database

```sql
USE fsadexam;
SELECT * FROM bookings;
```

You should see booking 102 but not 101 (deleted).

## Key Features Implemented

✅ **POST Operation**: Add new booking with manual ID
✅ **DELETE Operation**: Remove booking by ID
✅ **JPA/Hibernate**: Automatic table creation and management
✅ **Validation**: Booking ID must not be null
✅ **Error Handling**: Proper error messages for invalid operations
✅ **Package Structure**: com.klef.fsad.exam
✅ **Database**: fsadexam

## Common Issues & Solutions

**Issue**: Application won't start
- Solution: Check if MySQL is running and database exists

**Issue**: "Booking ID must not be null" error
- Solution: Always include bookingId in POST request

**Issue**: "Booking already exists" error
- Solution: Use a different, unique bookingId

**Issue**: Port 8080 already in use
- Solution: Change port in application.properties:
  ```
  server.port=8081
  ```

## Testing Checklist

- [ ] Application starts successfully
- [ ] POST request adds booking (Status 201)
- [ ] POST with duplicate ID fails (Status 400)
- [ ] POST without bookingId fails (Status 400)
- [ ] GET all bookings returns list
- [ ] GET by ID returns specific booking
- [ ] DELETE removes booking (Status 200)
- [ ] DELETE non-existent ID fails (Status 404)
- [ ] Database shows correct data

## Project Files

- **Model**: `com.klef.fsad.exam.model.Booking`
- **Repository**: `com.klef.fsad.exam.repository.BookingRepository`
- **Service**: `com.klef.fsad.exam.service.BookingService`
- **Controller**: `com.klef.fsad.exam.controller.BookingController`
- **Main Class**: `com.klef.fsad.exam.BookingManagementApplication`

## API Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/bookings | Add new booking |
| DELETE | /api/bookings/{id} | Delete booking |
| GET | /api/bookings | Get all bookings |
| GET | /api/bookings/{id} | Get booking by ID |

---
**Ready to submit!** All requirements completed.
