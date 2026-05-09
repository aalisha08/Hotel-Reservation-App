package api;

import model.*;
import service.ReservationService;
import java.util.*;

public class HotelResource {

    private final ReservationService service =
            ReservationService.getInstance();

    public void createCustomer(String f, String l, String email) {
        service.addCustomer(new Customer(f, l, email));
    }

    public Customer getCustomer(String email) {
        for (Customer c : service.getAllCustomers()) {
            if (c.getEmail().equalsIgnoreCase(email)) return c;
        }
        return null;
    }

    public Collection<IRoom> getAllRooms() {
        return service.getAllRooms();
    }

    public Collection<IRoom> findRooms(Date in, Date out) {
        return service.findAvailableRooms(in, out);
    }

    public Reservation bookRoom(Customer c, IRoom room,
                                Date in, Date out) {
        return service.reserveRoom(c, room, in, out);
    }

    public Collection<Reservation> getCustomerReservations(Customer c) {
        return service.getCustomerReservations(c);
    }
}