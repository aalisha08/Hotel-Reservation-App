package ui;

import api.AdminResource;
import model.*;

import java.util.Scanner;

public class AdminMenu {

    private static final AdminResource admin = new AdminResource();
    private static final Scanner sc = new Scanner(System.in);

    public static void showAdminMenu() {

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. View All Customers");
            System.out.println("4. View All Reservations");
            System.out.println("5. Back");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addRoom();
                        break;

                    case 2:
                        if (admin.getAllRooms().isEmpty()) {
                            System.out.println("No rooms found.");
                        } else {
                            admin.getAllRooms().forEach(System.out::println);
                        }
                        break;

                    case 3:
                        if (admin.getAllCustomers().isEmpty()) {
                            System.out.println("No customers found.");
                        } else {
                            admin.getAllCustomers().forEach(System.out::println);
                        }
                        break;

                    case 4:
                        if (admin.getAllReservations().isEmpty()) {
                            System.out.println("No reservations found.");
                        } else {
                            admin.getAllReservations().forEach(System.out::println);
                        }
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    private static void addRoom() {
        try {
            System.out.print("Enter room number: ");
            String roomNo = sc.nextLine();

            System.out.print("Enter price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Enter type (SINGLE/DOUBLE): ");
            RoomType type = RoomType.valueOf(sc.nextLine().toUpperCase());

            if (price == 0) {
                admin.addRoom(new FreeRoom(roomNo, type));
            } else {
                admin.addRoom(new Room(roomNo, price, type));
            }

            System.out.println("Room added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input. Room not added.");
        }
    }
}