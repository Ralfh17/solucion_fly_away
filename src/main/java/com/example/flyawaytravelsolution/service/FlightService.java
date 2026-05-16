package com.example.flyawaytravelsolution.service;

import com.example.flyawaytravelsolution.dto.request.RequestFlightDto;
import com.example.flyawaytravelsolution.dto.response.ResponseFlightDto;
import com.example.flyawaytravelsolution.dto.response.ResponseFlightSearchDto;
import com.example.flyawaytravelsolution.dto.response.ResponseIdDto;
import com.example.flyawaytravelsolution.exception.DuplicateFlightNumberException;
import com.example.flyawaytravelsolution.exception.FlightNotFoundException;
import com.example.flyawaytravelsolution.exception.InvalidFlightScheduleException;
import com.example.flyawaytravelsolution.model.Flight;
import com.example.flyawaytravelsolution.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final ModelMapper modelMapper;

    public ResponseIdDto createFlight(RequestFlightDto request) {

        if (!request.getEstDepartureTime().isBefore(request.getEstArrivalTime())) {
            throw new InvalidFlightScheduleException("Departure time must be before arrival time");
        }

        if (flightRepository.existsByFlightNumber(request.getFlightNumber())) {
            throw new DuplicateFlightNumberException("Flight number already exists");
        }

        Flight flight = modelMapper.map(request, Flight.class);

        Flight savedFlight = flightRepository.save(flight);

        return new ResponseIdDto(savedFlight.getId());
    }

    public ResponseFlightDto getFlightById(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new FlightNotFoundException("Flight not found"));

        return modelMapper.map(flight, ResponseFlightDto.class);
    }

    public ResponseFlightSearchDto searchFlights(
            String flightNumber,
            String airlineName,
            LocalDateTime from,
            LocalDateTime to
    ) {

        List<Flight> flights;

        if (from != null && to != null) {
            flights = flightRepository.findByEstDepartureTimeBetween(from, to);
        } else if (flightNumber != null && !flightNumber.isBlank()) {
            flights = flightRepository.findByFlightNumberContainingIgnoreCase(flightNumber);
        } else if (airlineName != null && !airlineName.isBlank()) {
            flights = flightRepository.findByAirlineNameContainingIgnoreCase(airlineName);
        } else {
            flights = flightRepository.findAll();
        }

        List<ResponseFlightDto> flightDtos = flights.stream()
                .map(flight -> modelMapper.map(flight, ResponseFlightDto.class))
                .toList();

        return new ResponseFlightSearchDto(flightDtos);
    }
}