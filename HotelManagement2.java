import java.util.*;

// Class for Room
class Room {
    int roomNumber;
    String type;
    double price;
    boolean isAvailable;

    Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isAvailable = true;
    }

    void bookRoom() {
        isAvailable = false;
    }

    void vacateRoom() {
        isAvailable = true;
    }
}

// Class for Customer
class Customer {
    int id;
    String name;
    String phone;

    Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
}

// Class for Booking
class Booking {
    int bookingId;
    Customer customer;
    Room room;
    int days;

    Booking(int bookingId, Customer customer, Room room, int days) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.days = days;
    }

    double calculateBill() {
        return days * room.price;
    }
}

// Main Class (name matches file: HotelManagement2.java)
public class HotelManagement2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        // Add sample rooms
        rooms.add(new Room(101, "Single", 1500));
        rooms.add(new Room(102, "Double", 2500));
        rooms.add(new Room(103, "Deluxe", 4000));

        System.out.println("Welcome to Simple Hotel Management System");
        int choice = 0, bookingCount = 1;   


        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Vacate a Room");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            if (!sc.hasNextInt()) { // guard against bad input
                sc.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Rooms:");
                    for (Room r : rooms) {
                        if (r.isAvailable)
                            System.out.println("Room " + r.roomNumber + " (" + r.type + ") - Rs " + r.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();
                    System.out.print("Enter your phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter room number to book: ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Invalid room number.");
                        break;
                    }
                    int roomNo = sc.nextInt();

                    Room selectedRoom = null;
                    for (Room r : rooms) {
                        if (r.roomNumber == roomNo && r.isAvailable) {
                            selectedRoom = r;
                            break;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room not available or invalid number.");
                        break;
                    }

                    System.out.print("Enter number of days to stay: ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Invalid number of days.");
                        break;
                    }
                    int days = sc.nextInt();

                    Customer c = new Customer(bookingCount, name, phone);
                    Booking b = new Booking(bookingCount, c, selectedRoom, days);
                    selectedRoom.bookRoom();
                    bookings.add(b);

                    System.out.println("\nBooking Successful!");
                    System.out.println("Booking ID: " + bookingCount);
                    System.out.println("Name: " + name);
                    System.out.println("Room No: " + selectedRoom.roomNumber);
                    System.out.println("Total Bill: Rs " + b.calculateBill());
                    bookingCount++;
                    break;

                case 3:
                    System.out.print("Enter room number to vacate: ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Invalid room number.");
                        break;
                    }
                    int vacateNo = sc.nextInt();
                    boolean found = false;
                    for (Room r : rooms) {
                        if (r.roomNumber == vacateNo && !r.isAvailable) {
                            r.vacateRoom();
                            found = true;
                            System.out.println("Room " + vacateNo + " is now available.");
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Room not found or already vacant.");
                    break;

                case 4:
                    System.out.println("Thank you for using Hotel Management System!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
