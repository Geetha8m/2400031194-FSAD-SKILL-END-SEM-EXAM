package com.klef.fsad.exam.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@Service
public class BookingService {
	@Autowired
    private BookingRepository repo;

    // Add Booking
    public Booking addBooking(Booking booking) {
        return repo.save(booking);
    }

    // Delete Booking
    public String deleteBooking(int id) {
        Optional<Booking> b = repo.findById(id);

        if (b.isPresent()) {
            repo.deleteById(id);
            return "Booking Deleted Successfully";
        } else {
            return "Booking Not Found";
        }
    }
}

