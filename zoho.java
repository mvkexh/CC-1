import java.util.*;

class Slot {
    int id;
    String type; // bike, car, truck
    boolean occupied;

    Slot(int id, String type) {
        this.id = id;
        this.type = type;
        this.occupied = false;
    }
}

class Vehicle {
    String number;
    String type;
    int entryTime;

    Vehicle(String number, String type, int entryTime) {
        this.number = number;
        this.type = type;
        this.entryTime = entryTime;
    }
}

public class Main {
    static List<Slot> slots = new ArrayList<>();
    static Map<String, Slot> parked = new HashMap<>();
    static Map<String, Vehicle> vehicles = new HashMap<>();

    static int getPrice(String type, int hours) {
        int base = 0;
        if (type.equals("bike")) base = 10;
        else if (type.equals("car")) base = 20;
        else base = 30;

        // peak hours extra
        if (hours > 5) base += 10;

        return base * hours;
    }

    static void park(Vehicle v) {
        for (Slot s : slots) {
            if (!s.occupied && s.type.equals(v.type)) {
                s.occupied = true;
                parked.put(v.number, s);
                vehicles.put(v.number, v);
                System.out.println("Parked at slot: " + s.id);
                return;
            }
        }
        System.out.println("No slot available");
    }

    static void leave(String number, int exitTime) {
        if (!parked.containsKey(number)) {
            System.out.println("Vehicle not found");
            return;
        }

        Slot s = parked.get(number);
        Vehicle v = vehicles.get(number);

        int hours = exitTime - v.entryTime;
        int bill = getPrice(v.type, hours);

        s.occupied = false;
        parked.remove(number);
        vehicles.remove(number);

        System.out.println("Bill: " + bill);
    }

    public static void main(String[] args) {
        // create slots
        slots.add(new Slot(1, "car"));
        slots.add(new Slot(2, "car"));
        slots.add(new Slot(3, "bike"));
        slots.add(new Slot(4, "truck"));

        // simulation
        park(new Vehicle("TN01", "car", 1));
        park(new Vehicle("TN02", "bike", 2));

        leave("TN01", 7); // 6 hours
        leave("TN02", 4); // 2 hours
    }
}