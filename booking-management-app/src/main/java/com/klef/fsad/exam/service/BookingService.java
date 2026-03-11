package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    /**
     * Add a new booking
     * @param booking Booking object with manually provided ID
     * @return Saved booking
     */
    public Booking addBooking(Booking booking) {
        if (booking.getBookingId() == null) {
            throw new IllegalArgumentException("Booking ID must not be null");
        }

        // Check if booking ID already exists
        if (bookingRepository.existsById(booking.getBookingId())) {
            throw new IllegalArgumentException("Booking with ID " + booking.getBookingId() + " already exists");
        }

        return bookingRepository.save(booking);
    }

    /**
     * Delete booking by ID
     * @param bookingId ID of the booking to delete
     * @return true if deleted, false if not found
     */
    public boolean deleteBooking(Long bookingId) {
        if (bookingRepository.existsById(bookingId)) {
            bookingRepository.deleteById(bookingId);
            return true;
        }
        return false;
    }

    /**
     * Get all bookings
     * @return List of all bookings
     */
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    /**
     * Get booking by ID
     * @param bookingId ID of the booking
     * @return Optional containing booking if found
     */
    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
}
