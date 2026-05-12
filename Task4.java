
import java.util.ArrayList;
import java.util.Scanner;

// Room Class
class Room {

    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }

    void displayRoom() {

        System.out.println("Room No : " + roomNumber);
        System.out.println("Category: " + category);
        System.out.println("Price   : $" + price);
        System.out.println("Status  : " + (isBooked ? "Booked" : "Available"));
        System.out.println("--------------------------");
    }
}

// Main Class
public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();

        // Adding rooms
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Deluxe", 2000));
        rooms.add(new Room(103, "Suite", 3500));

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ROOM DETAILS =====");

                    for (Room room : rooms) {
                        room.displayRoom();
                    }

                    break;

                case 2:

                    System.out.print("Enter Room Number to Book: ");
                    int bookRoom = sc.nextInt();

                    boolean found = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == bookRoom) {

                            found = true;

                            if (!room.isBooked) {

                                room.isBooked = true;

                                System.out.println("Room Booked Successfully!");
                                System.out.println("Payment of $" + room.price + " completed.");

                            } else {
                                System.out.println("Room already booked!");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Room not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Room Number to Cancel Booking: ");
                    int cancelRoom = sc.nextInt();

                    found = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == cancelRoom) {

                            found = true;

                            if (room.isBooked) {

                                room.isBooked = false;

                                System.out.println("Booking Cancelled Successfully!");

                            } else {
                                System.out.println("Room is not booked.");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Room not found!");
                    }

                    break;

                case 4:
                    System.out.println("Thank You for Using Hotel Reservation System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
