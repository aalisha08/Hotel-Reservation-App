package api;

import model.*;
import service.ReservationService;
import java.util.*;

public class AdminResource {

    private final ReservationService service =
            ReservationService.getInstance();

    public void addRoom(IRoom room) {
        service.addRoom(room);
    }

    public Collection<IRoom> getAllRooms() {
        return service.getAllRooms();
    }

    public Collection<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    public Collection<Reservation> getAllReservations() {
        return service.getAllReservations();
    }
}