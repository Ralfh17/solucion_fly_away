package com.example.flyawaytravelsolution.controller;

import com.example.flyawaytravelsolution.dto.request.RequestBookingDto;
import com.example.flyawaytravelsolution.dto.request.RequestFlightDto;
import com.example.flyawaytravelsolution.dto.response.ResponseBookingDto;
import com.example.flyawaytravelsolution.dto.response.ResponseFlightSearchDto;
import com.example.flyawaytravelsolution.dto.response.ResponseIdDto;
import com.example.flyawaytravelsolution.model.User;
import com.example.flyawaytravelsolution.service.BookingService;
import com.example.flyawaytravelsolution.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<ResponseIdDto> createFlight(@Valid @RequestBody RequestFlightDto request) {
        ResponseIdDto response = flightService.createFlight(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<ResponseFlightSearchDto> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        ResponseFlightSearchDto response = flightService.searchFlights(
                flightNumber,
                airlineName,
                from,
                to
        );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/book")
    public ResponseEntity<ResponseIdDto> bookFlight(@Valid @RequestBody RequestBookingDto request) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        User user = (User) authentication.getPrincipal();

        Long customerId = user.getId();

        ResponseIdDto response = bookingService.bookFlight(request, customerId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<ResponseBookingDto> getBookingById(@PathVariable Long id) {
        ResponseBookingDto response = bookingService.getBookingById(id);
        return ResponseEntity.ok(response);
    }
}