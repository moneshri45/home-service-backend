package com.mt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mt.entity.Booking;
import com.mt.repository.BookingRepository;

import java.util.List;

@RestController
//@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepo;

    // Book service
    @PostMapping("/book")
    public Booking bookService(@RequestBody Booking booking) {
        booking.setStatus("PENDING");
        return bookingRepo.save(booking);
    }

    // View all bookings (Admin)
    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return bookingRepo.findAll();
    }
    @GetMapping("/my-bookings/{userName}")
    public List<Booking> getMyBookings(@PathVariable String userName) {
        return bookingRepo.findByUserName(userName);
    }
    
    @PutMapping("/booking/{id}/status")
    public Booking updateBookingStatus(
            @PathVariable int id,
            @RequestParam String status) {

        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!"PENDING".equals(booking.getStatus())) {
            return booking;
        }

        booking.setStatus(status.split(",")[0]); 
        return bookingRepo.save(booking);
    }



    @DeleteMapping("/booking/{id}")
    public void deleteBooking(@PathVariable int id) {
    	bookingRepo.deleteById(id);
    }

}
