package com.fastandfurious.reindeer.service;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import dev.langchain4j.agent.tool.Tool;

@Component
public class BookingTools {
    private final FlightService flightService;

    public BookingTools(FlightService flightService) {
        this.flightService = flightService;
    }

    @Tool
    public BookingDetails getBookingDetails(String bookingNumber, String firstName, String lastName) {
        return flightService.getBookingDetails(bookingNumber, firstName, lastName);
    }

    @Tool
    public void changeBooking(String bookingNumber, String firstName, String lastName, LocalDate newDate, String from, String to) {
        flightService.changeBooking(bookingNumber, firstName, lastName, newDate, from, to);
    }

    @Tool
    public void cancelBooking(String bookingNumber, String firstName, String lastName) {
        flightService.cancelBooking(bookingNumber, firstName, lastName);
    }
}
