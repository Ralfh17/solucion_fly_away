package com.example.flyawaytravelsolution.event;

public class BookingCreatedEvent {

    private final Long bookingId;

    public BookingCreatedEvent(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getBookingId() {
        return bookingId;
    }
}