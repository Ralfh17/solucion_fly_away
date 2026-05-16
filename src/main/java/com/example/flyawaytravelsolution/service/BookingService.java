package com.example.flyawaytravelsolution.service;

import com.example.flyawaytravelsolution.dto.request.RequestBookingDto;
import com.example.flyawaytravelsolution.dto.response.ResponseBookingDto;
import com.example.flyawaytravelsolution.dto.response.ResponseIdDto;
import com.example.flyawaytravelsolution.event.BookingCreatedEvent;
import com.example.flyawaytravelsolution.exception.BookingNotFoundException;
import com.example.flyawaytravelsolution.exception.FlightNotFoundException;
import com.example.flyawaytravelsolution.exception.NoAvailableSeatsException;
import com.example.flyawaytravelsolution.exception.UserNotFoundException;
import com.example.flyawaytravelsolution.model.Booking;
import com.example.flyawaytravelsolution.model.Flight;
import com.example.flyawaytravelsolution.model.User;
import com.example.flyawaytravelsolution.repository.BookingRepository;
import com.example.flyawaytravelsolution.repository.FlightRepository;
import com.example.flyawaytravelsolution.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public ResponseIdDto bookFlight(RequestBookingDto request, Long customerId) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new FlightNotFoundException("Flight not found"));

        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (flight.getAvailableSeats() <= 0) {
            throw new NoAvailableSeatsException("No available seats for this flight");
        }

        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setCustomer(customer);
        booking.setBookingDate(LocalDateTime.now());

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);

        flightRepository.save(flight);
        Booking savedBooking = bookingRepository.save(booking);

        eventPublisher.publishEvent(new BookingCreatedEvent(savedBooking.getId()));

        return new ResponseIdDto(savedBooking.getId());
    }

    public ResponseBookingDto getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));

        return mapToResponseBookingDto(booking);
    }

    private ResponseBookingDto mapToResponseBookingDto(Booking booking) {

        Flight flight = booking.getFlight();
        User customer = booking.getCustomer();

        return new ResponseBookingDto(
                booking.getId(),
                booking.getBookingDate(),
                flight.getId(),
                flight.getFlightNumber(),
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName()
        );
    }
}