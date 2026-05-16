package com.example.flyawaytravelsolution.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestFlightDto {

    @NotBlank(message = "Airline name is required")
    private String airlineName;

    @NotBlank(message = "Flight number is required")
    @Pattern(
            regexp = "^[A-Z0-9]{1,6}$",
            message = "Flight number must contain only A-Z and 0-9, with maximum 6 characters"
    )
    private String flightNumber;

    @NotNull(message = "Estimated departure time is required")
    private LocalDateTime estDepartureTime;

    @NotNull(message = "Estimated arrival time is required")
    private LocalDateTime estArrivalTime;

    @NotNull(message = "Available seats is required")
    @Positive(message = "Available seats must be greater than 0")
    private Integer availableSeats;
}