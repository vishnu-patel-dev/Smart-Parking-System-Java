import java.util.ArrayList;
import java.util.Scanner;

public class SmartParkingSystem {
    static class Vehicle {
        String number;
        String type;
        int hours;
        Vehicle(String number, String type, int hours) {
            this.number = number; this.type = type; this.hours = hours;
        }
        int fee() { return hours * (type.equals("2W") ? 20 : 50); }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n=== SMART PARKING MANAGEMENT ===");
            System.out.println("1. Add vehicle\n2. View parked vehicles\n3. Remove vehicle / Calculate fee\n4. Exit");
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) { sc.next(); System.out.print("Enter a number: "); }
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Vehicle number: ");
                    String number = sc.nextLine().trim().toUpperCase();
                    System.out.print("Vehicle type (2W/4W): ");
                    String type = sc.nextLine().trim().toUpperCase();
                    if (!type.equals("2W") && !type.equals("4W")) {
                        System.out.println("Invalid vehicle type."); break;
                    }
                    System.out.print("Parking hours: ");
                    if (!sc.hasNextInt()) { sc.nextLine(); System.out.println("Enter valid hours."); break; }
                    int hours = sc.nextInt(); sc.nextLine();
                    if (hours <= 0) { System.out.println("Hours must be greater than zero."); break; }
                    vehicles.add(new Vehicle(number, type, hours));
                    System.out.println("Vehicle added successfully.");
                    break;
                case 2:
                    if (vehicles.isEmpty()) System.out.println("No vehicles parked.");
                    for (Vehicle v : vehicles)
                        System.out.println(v.number + " | " + v.type + " | " + v.hours + " hour(s)");
                    break;
                case 3:
                    System.out.print("Enter vehicle number: ");
                    String search = sc.nextLine().trim().toUpperCase();
                    Vehicle found = null;
                    for (Vehicle v : vehicles) if (v.number.equals(search)) { found = v; break; }
                    if (found == null) System.out.println("Vehicle not found.");
                    else {
                        System.out.println("Parking fee: ₹" + found.fee());
                        vehicles.remove(found);
                        System.out.println("Vehicle removed.");
                    }
                    break;
                case 4: System.out.println("Thank you."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        sc.close();
    }
}
