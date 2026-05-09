package ui;

import api.*;
import model.*;

import java.text.SimpleDateFormat;
import java.util.*;

public class MainMenu {

    private static final HotelResource hotel = new HotelResource();
    private static final AdminResource admin = new AdminResource();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        admin.addRoom(new Room("101", 1000.0, RoomType.SINGLE));
        admin.addRoom(new Room("102", 1500.0, RoomType.DOUBLE));
        admin.addRoom(new FreeRoom("103", RoomType.SINGLE));

        try {
            hotel.createCustomer("Aalisha", "A", "aalisha@gmail.com");
            hotel.createCustomer("Arshath", "A", "arshath@gmail.com");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        while (true) {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Add Customer");
            System.out.println("3. Find Rooms");
            System.out.println("4. Book Room");
            System.out.println("5. My Reservations");
            System.out.println("6. Admin");
            System.out.println("7. Exit");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        hotel.getAllRooms().forEach(System.out::println);
                        break;
                    case 2:
                        addCustomer();
                        break;
                    case 3:
                        findRooms();
                        break;
                    case 4:
                        bookRoom();
                        break;
                    case 5:
                        viewReservations();
                        break;
                    case 6:
                        AdminMenu.showAdminMenu();
                        break;
                    case 7:
                        System.out.println("Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }

    private static void addCustomer() {
        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            System.out.println("Invalid email format");
            return;
        }

        try {
            System.out.print("First Name: ");
            String first = sc.nextLine();
            System.out.print("Last Name: ");
            String last = sc.nextLine();

            hotel.createCustomer(first, last, email);
            System.out.println("Customer added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void findRooms() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("d-M-yyyy");
            sdf.setLenient(false);

            System.out.print("Enter check-in date: ");
            Date in = sdf.parse(sc.nextLine().trim());

            if (in.before(new Date())) {
                System.out.println("Past date not allowed");
                return;
            }

            System.out.print("Enter check-out date: ");
            Date out = sdf.parse(sc.nextLine().trim());

            if (out.before(in) || out.equals(in)) {
                System.out.println("Invalid date range");
                return;
            }

            Collection<IRoom> rooms = hotel.findRooms(in, out);

            if (rooms.isEmpty()) {
                System.out.println("No rooms available. Checking +7 days...");

                Calendar cal = Calendar.getInstance();

                cal.setTime(in);
                cal.add(Calendar.DATE, 7);
                Date newIn = cal.getTime();

                cal.setTime(out);
                cal.add(Calendar.DATE, 7);
                Date newOut = cal.getTime();

                Collection<IRoom> recommended = hotel.findRooms(newIn, newOut);

                if (recommended.isEmpty()) {
                    System.out.println("No rooms available even after 7 days.");
                    return;
                }

                System.out.println("\nRecommended Rooms:");
                recommended.forEach(System.out::println);

                System.out.print("\nDo you want to book these dates? (yes/no): ");
                String choice = sc.nextLine().trim();

                if (choice.equalsIgnoreCase("yes")) {
                    bookRecommendedRoom(newIn, newOut, recommended);
                }

            } else {
                System.out.println("Available rooms:");
                rooms.forEach(System.out::println);
            }

        } catch (Exception e) {
            System.out.println("Invalid date format");
        }
    }

    private static void bookRecommendedRoom(Date in, Date out, Collection<IRoom> rooms) {
        try {
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            Customer c = hotel.getCustomer(email);
            if (c == null) {
                System.out.println("Customer not found");
                return;
            }

            System.out.print("Enter room number: ");
            String roomNo = sc.nextLine();

            IRoom selected = null;
            for (IRoom r : rooms) {
                if (r.getRoomNumber().equals(roomNo)) {
                    selected = r;
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Invalid room selection");
                return;
            }

            Reservation res = hotel.bookRoom(c, selected, in, out);
            System.out.println("Room booked successfully!");
            System.out.println(res);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void bookRoom() {
    try {
        SimpleDateFormat sdf = new SimpleDateFormat("d-M-yyyy");
        sdf.setLenient(false);

        System.out.print("Enter check-in date: ");
        Date in = sdf.parse(sc.nextLine().trim());

        if (in.before(new Date())) {
            System.out.println("Past date not allowed");
            return;
        }

        System.out.print("Enter check-out date: ");
        Date out = sdf.parse(sc.nextLine().trim());

        if (out.before(in) || out.equals(in)) {
            System.out.println("Invalid date range");
            return;
        }

        Collection<IRoom> rooms = hotel.findRooms(in, out);

        if (rooms.isEmpty()) {
            System.out.println("No rooms available. Checking +7 days...");

            Calendar cal = Calendar.getInstance();

            cal.setTime(in);
            cal.add(Calendar.DATE, 7);
            Date newIn = cal.getTime();

            cal.setTime(out);
            cal.add(Calendar.DATE, 7);
            Date newOut = cal.getTime();

            Collection<IRoom> recommended = hotel.findRooms(newIn, newOut);

            if (recommended.isEmpty()) {
                System.out.println("No rooms available even after 7 days.");
                return;
            }

            System.out.println("\nRecommended Rooms:");
            recommended.forEach(System.out::println);

            System.out.print("\nDo you want to book these dates? (yes/no): ");
            String choice = sc.nextLine().trim();

            if (choice.equalsIgnoreCase("yes")) {
                bookRecommendedRoom(newIn, newOut, recommended);
            }

            return;
        }

        System.out.println("\nAvailable Rooms:");
        rooms.forEach(System.out::println);

        System.out.print("Enter email: ");
        Customer c = hotel.getCustomer(sc.nextLine().trim());

        if (c == null) {
            System.out.println("Customer not found");
            return;
        }

        System.out.print("Enter room number: ");
        String roomNo = sc.nextLine().trim();

        IRoom selected = null;
        for (IRoom r : rooms) {
            if (r.getRoomNumber().equals(roomNo)) {
                selected = r;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Invalid room selection");
            return;
        }

        Reservation res = hotel.bookRoom(c, selected, in, out);
        System.out.println("Room booked successfully!");
        System.out.println(res);

    } catch (Exception e) {
        System.out.println("Invalid input");
    }
}
    private static void viewReservations() {
        System.out.print("Enter email: ");
        Customer c = hotel.getCustomer(sc.nextLine());

        if (c == null) {
            System.out.println("Customer not found");
            return;
        }

        Collection<Reservation> res = hotel.getCustomerReservations(c);

        if (res.isEmpty()) {
            System.out.println("No reservations found");
        } else {
            res.forEach(System.out::println);
        }
    }
}