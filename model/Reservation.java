package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Reservation {

    private final Customer customer;
    private final IRoom room;
    private final Date checkInDate;
    private final Date checkOutDate;

    public Reservation(Customer c, IRoom r, Date in, Date out) {
        this.customer = c;
        this.room = r;
        this.checkInDate = in;
        this.checkOutDate = out;
    }

    public Customer getCustomer() { return customer; }
    public IRoom getRoom() { return room; }
    public Date getCheckInDate() { return checkInDate; }
    public Date getCheckOutDate() { return checkOutDate; }

   @Override
public String toString() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    return "Reservation: " + customer +
           " | Room: " + room +
           " | From: " + sdf.format(checkInDate) +
           " To: " + sdf.format(checkOutDate);
}
}