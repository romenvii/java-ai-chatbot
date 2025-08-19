package com.fastandfurious.reindeer.service;

import org.springframework.stereotype.Service;
import com.fastandfurious.reindeer.data.*;
import com.fastandfurious.reindeer.service.BookingDetails;

import java.time.LocalDate;
import java.util.*;

@Service
public class FlightService {

    private final BookingData db;

    public FlightService() {
        db = new BookingData();

        initDemoData();
    }

    private void initDemoData() {
        List<String> firstNames = List.of("Romen", "Anaila", "Marcus", "Eudi", "Clark");
        List<String> lastNames = List.of("Perez", "Cooks", "Allen", "Ayala", "Kent");
        List<String> airportCodes = List.of("LAX", "SFO", "JFK", "LHR", "CDG", "ARN", "HEL", "TXL", "MUC", "FRA", "MAD", "SJC");
        Random random =  new Random();

        var customers = new ArrayList<Customer>();
        var bookings = new ArrayList<Booking>();

        for (int i = 0; i < 5; i++) {
            String firstName = firstNames.get(i);
            String lastName = lastNames.get(i);
            String from = airportCodes.get(random.nextInt(airportCodes.size()));
            String to = airportCodes.get(random.nextInt(airportCodes.size()));
            BookingClass bookingClass = BookingClass.values()[random.nextInt(BookingClass.values().length)];
            Customer customer = new Customer();
            customer.setFirstName(firstName);
            customer.setLastName(lastName);

            LocalDate date = LocalDate.now().plusDays(2*i);

            Booking booking = new Booking("10" + (i + 1), date, customer, BookingStatus.CONFIRMED, from, to, bookingClass);
            customer.getBookings().add(booking);

            customers.add(customer);
            bookings.add(booking);
        }

        //Reset the database on every start
            db.setCustomers(customers);
            db.setBookings(bookings);

            System.out.println("Demo data initialized");
    }

    public List<BookingDetails> getBookings() {
        return db.getBookings().stream().map(this::toBookingDetails).toList();
    }

    private Booking findBooking(String bookingNumber, String firstName, String lastName) {
        return db.getBookings().stream()
                .filter(b -> b.getBookingNumber().equalsIgnoreCase(bookingNumber))
                .filter(b -> b.getCustomer().getFirstName().equalsIgnoreCase(firstName))
                .filter(b -> b.getCustomer().getLastName().equalsIgnoreCase(lastName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));
    }

    public BookingDetails getBookingDetails(String bookingNumber, String firstName, String lastName) {
        var booking = findBooking(bookingNumber, firstName, lastName);
        return toBookingDetails(booking);
    }

    public void changeBooking(String bookingNumber, String firstName, String lastName, 
                            LocalDate newFlightDate, String newDepartureAirport, String newArrivalAirport) {
                                var booking = findBooking(bookingNumber, firstName, lastName);
                                if (booking.getDate().isBefore(LocalDate.now().plusDays(1))) {
                                    throw new IllegalArgumentException("Booking cannot be changed within 24 hours of flight date");
                                }
                                booking.setDate(newFlightDate);
                                booking.setFrom(newDepartureAirport);
                                booking.setTo(newArrivalAirport);
    }

    public void cancelBooking(String bookingNumber, String firstName, String lastName) {
        var booking = findBooking(bookingNumber, firstName, lastName);
        if (booking.getDate().isBefore(LocalDate.now().plusDays(2))) {
            throw new IllegalArgumentException("Booking cannot be canceled within 48 hours of flight date");
        }
        booking.setBookingStatus(BookingStatus.CANCELLED);
    }

    private BookingDetails toBookingDetails(Booking booking) {
        return new BookingDetails(
            booking.getBookingNumber(),
            booking.getCustomer().getFirstName(),
            booking.getCustomer().getLastName(),
            booking.getDate(),
            booking.getBookingStatus(),
            booking.getFrom(),
            booking.getTo(),
            booking.getBookingClass().toString()
        );
    }
}