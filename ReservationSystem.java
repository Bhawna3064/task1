import java.util.*;

class User {
    String username;
    String password;

    User(String u, String p) {
        username = u;
        password = p;
    }

    boolean authenticate(String u, String p) {
        return username.equals(u) && password.equals(p);
    }
}

class Reservation {
    static int counter = 1000;
    int pnr;
    String name, trainNo, trainName, classType, date, from, to;

    Reservation(String name, String trainNo, String trainName, String classType, String date, String from, String to) {
        this.pnr = counter++;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    void display() {
        System.out.println("PNR: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Train No: " + trainNo);
        System.out.println("Train Name: " + trainName);
        System.out.println("Class: " + classType);
        System.out.println("Date: " + date);
        System.out.println("From: " + from + " To: " + to);
    }
}

public class ReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static User user = new User("admin", "1234");
    static Map<Integer, Reservation> reservations = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("Welcome to Online Reservation System");
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        if (!user.authenticate(u, p)) {
            System.out.println("Invalid credentials. Access denied.");
            return;
        }

        while (true) {
            System.out.println("\n1. Book Ticket\n2. Cancel Ticket\n3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> bookTicket();
                case 2 -> cancelTicket();
                case 3 -> {
                    System.out.println("Thank you for using the system!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    static void bookTicket() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Train No: ");
        String trainNo = sc.nextLine();
        String trainName = getTrainName(trainNo);
        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();
        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();

        Reservation r = new Reservation(name, trainNo, trainName, classType, date, from, to);
        reservations.put(r.pnr, r);
        System.out.println("Ticket booked successfully! Your PNR is: " + r.pnr);
    }

    static void cancelTicket() {
        System.out.print("Enter PNR to cancel: ");
        int pnr = sc.nextInt();
        sc.nextLine(); // consume newline

        if (reservations.containsKey(pnr)) {
            System.out.println("Ticket Details:");
            reservations.get(pnr).display();
            System.out.print("Confirm cancellation (yes/no): ");
            String confirm = sc.nextLine();
            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(pnr);
                System.out.println("Ticket cancelled successfully.");
            } else {
                System.out.println("Cancellation aborted.");
            }
        } else {
            System.out.println("PNR not found.");
        }
    }

    static String getTrainName(String trainNo) {
        // Dummy train name lookup
        return switch (trainNo) {
            case "12345" -> "Rajdhani Express";
            case "54321" -> "Shatabdi Express";
            default -> "Generic Express";
        };
    }
}



