import java.util.Scanner;

public class ParkSmart {

    static Scanner sc = new Scanner(System.in);

    static final int ROWS = 2;
    static final int COLS = 5;
    static final int TOTAL_SLOTS = ROWS * COLS;

    static String[] parkingSlots = new String[TOTAL_SLOTS];

    // Display parking slots in a grid layout
    static void displayParking() {
        System.out.println("\n===== PARKING AREA =====");

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {

                int index = i * COLS + j;

                if (parkingSlots[index] == null) {
                    System.out.printf("[%02d:FREE] ", index + 1);
                } else {
                    System.out.printf("[%02d:FULL] ", index + 1);
                }
            }
            System.out.println();
        }

        System.out.println("\n===== SLOT DETAILS =====");

        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (parkingSlots[i] == null) {
                System.out.println("Slot " + (i + 1) + ": Available");
            } else {
                System.out.println("Slot " + (i + 1) +
                        ": " + parkingSlots[i]);
            }
        }
    }

    // Find a vehicle using linear search
    static int findVehicle(String vehicle) {
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (parkingSlots[i] != null &&
                    parkingSlots[i].equalsIgnoreCase(vehicle)) {
                return i;
            }
        }
        return -1;
    }

    // Park a new vehicle
    static void parkVehicle() {
        System.out.print("\nEnter vehicle number: ");
        String vehicle = sc.nextLine().trim();

        if (vehicle.isEmpty()) {
            System.out.println("Invalid vehicle number!");
            return;
        }

        if (findVehicle(vehicle) != -1) {
            System.out.println("Vehicle is already parked!");
            return;
        }

        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (parkingSlots[i] == null) {
                parkingSlots[i] = vehicle;

                System.out.println("\nVehicle parked successfully!");
                System.out.println("Assigned parking slot: " + (i + 1));
                return;
            }
        }

        System.out.println("Parking area is full!");
    }

    // Remove a parked vehicle
    static void removeVehicle() {
        System.out.print("\nEnter vehicle number to remove: ");
        String vehicle = sc.nextLine().trim();

        int index = findVehicle(vehicle);

        if (index != -1) {
            parkingSlots[index] = null;
            System.out.println("Vehicle removed successfully!");
            System.out.println("Slot " + (index + 1) + " is now available.");
        } else {
            System.out.println("Vehicle not found!");
        }
    }

    // Search for a vehicle
    static void searchVehicle() {
        System.out.print("\nEnter vehicle number to search: ");
        String vehicle = sc.nextLine().trim();

        int index = findVehicle(vehicle);

        if (index != -1) {
            System.out.println("Vehicle found!");
            System.out.println("Parking slot: " + (index + 1));
        } else {
            System.out.println("Vehicle not found!");
        }
    }

    // Sort parked vehicle numbers alphabetically
    static void sortVehicles() {
        String[] vehicles = new String[TOTAL_SLOTS];
        int count = 0;

        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (parkingSlots[i] != null) {
                vehicles[count] = parkingSlots[i];
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No vehicles available to sort!");
            return;
        }

        // Bubble sort
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {

                if (vehicles[j].compareToIgnoreCase(
                        vehicles[j + 1]) > 0) {

                    String temp = vehicles[j];
                    vehicles[j] = vehicles[j + 1];