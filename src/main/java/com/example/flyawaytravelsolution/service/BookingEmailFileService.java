package com.example.flyawaytravelsolution.service;

import com.example.flyawaytravelsolution.model.Booking;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class BookingEmailFileService {

    public void generateBookingEmailFile(Booking booking) {
        String fileName = "flight_booking_email_" + booking.getId() + ".txt";

        String content = """
                Flight Booking Confirmation

                Booking ID: %d
                Customer: %s %s
                Flight Number: %s
                Booking Date: %s
                Departure Date: %s
                """.formatted(
                booking.getId(),
                booking.getCustomer().getFirstName(),
                booking.getCustomer().getLastName(),
                booking.getFlight().getFlightNumber(),
                booking.getBookingDate(),
                booking.getFlight().getEstDepartureTime()
        );

        try {
            Files.writeString(Path.of(fileName), content);
            System.out.println("Email confirmation file created: " + fileName);
        } catch (IOException e) {
            throw new RuntimeException("Error creating booking email file", e);
        }
    }
}