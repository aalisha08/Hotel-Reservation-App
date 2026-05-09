package service;

import model.*;
import java.util.*;

public class ReservationService {

    private static final ReservationService instance = new ReservationService();

    private final Map<String, IRoom> rooms = new HashMap<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public static ReservationService getInstance() {
        return instance;
    }

    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Collection<IRoom> findAvailableRooms(Date in, Date out) {
        List<IRoom> available = new ArrayList<>(rooms.values());

        for (Reservation r : reservations) {
            if (r.getCheckInDate().before(out) &&
                r.getCheckOutDate().after(in)) {
                available.remove(r.getRoom());
            }
        }
        return available;
    }

    public Reservation reserveRoom(Customer c, IRoom room,
                                   Date in, Date out) {

        if (out.before(in) || out.equals(in))
            throw new IllegalArgumentException("Invalid date range");

        if (in.before(new Date()))
            throw new IllegalArgumentException("Past date not allowed");

        for (Reservation r : reservations) {
            if (r.getRoom().equals(room) &&
                r.getCheckInDate().before(out) &&
                r.getCheckOutDate().after(in)) {
                throw new IllegalArgumentException("Room already booked");
            }
        }

        Reservation res = new Reservation(c, room, in, out);
        reservations.add(res);
        return res;
    }

    public Collection<Reservation> getCustomerReservations(Customer c) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getCustomer().equals(c)) result.add(r);
        }
        return result;
    }

    public Collection<Reservation> getAllReservations() {
        return reservations;
    }
}