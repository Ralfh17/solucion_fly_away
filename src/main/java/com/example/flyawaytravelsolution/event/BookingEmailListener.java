package com.example.flyawaytravelsolution.event;

import com.example.flyawaytravelsolution.model.Booking;
import com.example.flyawaytravelsolution.repository.BookingRepository;
import com.example.flyawaytravelsolution.service.BookingEmailFileService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Component
@RequiredArgsConstructor
public class BookingEmailListener {

    private final BookingRepository bookingRepository;
    private final BookingEmailFileService bookingEmailFileService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleBookingCreatedEvent(BookingCreatedEvent event) {

        Booking booking = bookingRepository.findById(event.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingEmailFileService.generateBookingEmailFile(booking);
    }
}