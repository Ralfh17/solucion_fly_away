package com.example.flyawaytravelsolution.controller;

import com.example.flyawaytravelsolution.dto.response.ResponseBookingDto;
import com.example.flyawaytravelsolution.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flight/book")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBookingDto> getBookingById(@PathVariable Long id) {
        ResponseBookingDto response = bookingService.getBookingById(id);
        return ResponseEntity.ok(response);
    }
}