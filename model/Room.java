package model;

public class Room implements IRoom {

    private final String roomNumber;
    private final Double price;
    private final RoomType type;

    public Room(String roomNumber, Double price, RoomType type) {
        if (roomNumber == null || roomNumber.isEmpty())
            throw new IllegalArgumentException("Invalid room number");
        if (price < 0)
            throw new IllegalArgumentException("Price cannot be negative");

        this.roomNumber = roomNumber;
        this.price = price;
        this.type = type;
    }

    public String getRoomNumber() { return roomNumber; }
    public Double getRoomPrice() { return price; }
    public RoomType getRoomType() { return type; }
    public boolean isFree() { return price == 0; }

    @Override
    public String toString() {
        return "Room " + roomNumber + " | " + type + " | Price: " + price;
    }
}