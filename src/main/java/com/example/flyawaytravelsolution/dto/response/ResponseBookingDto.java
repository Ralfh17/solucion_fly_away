package com.example.flyawaytravelsolution.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseBookingDto {

    private Long id;
    private LocalDateTime bookingDate;

    private Long flightId;
    private String flightNumber;

    private Long customerId;
    private String customerFirstName;
    private String customerLastName;
}