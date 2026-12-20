import java.util.Scanner;


interface PasswordClient {
    void alarm();
    void setMyProtector(PasswordProtector theProtector);
}

interface Door {
    void lock();
    void unlock();
}



class PasswordProtector {
    private int safeNumber;
    private PasswordClient myClient;

    public void register(int code, PasswordClient client) {
        this.safeNumber = code;
        this.myClient = client;
        client.setMyProtector(this);
    }

    public void check(int code) {
        if (code != safeNumber) {
            myClient.alarm();
        } else {
            System.out.println("Code accepted. Door is unlocking...");
        }
    }
}



class DoorPasswordAdapter implements PasswordClient {
    private ProtectedDoor door;
    private PasswordProtector protector;

    public DoorPasswordAdapter(ProtectedDoor door) {
        this.door = door;
    }

    @Override
    public void alarm() {

        door.alarm();
    }

    @Override
    public void setMyProtector(PasswordProtector theProtector) {
        this.protector = theProtector;
    }

    public PasswordProtector getProtector() {
        return this.protector;
    }
}

class ProtectedDoor implements Door {
    private boolean locked;
    private DoorPasswordAdapter adapter;

    public ProtectedDoor() {
        this.adapter = new DoorPasswordAdapter(this);
        this.locked = true;
    }

    public void registerWith(PasswordProtector protector, int code) {
        protector.register(code, this.adapter);
    }

    @Override
    public void lock() {
        locked = true;
        System.out.println("Door locked.");
    }

    @Override
    public void unlock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter code (Part A - Delegation): ");
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

            if (adapter.getProtector() != null) {
                adapter.getProtector().check(number);
            }
        }
    }

    public void alarm() {
        System.out.println("ALARM: Intruder detected! (Part A Implementation)");
    }
}


public class ISP_Delegation {
    public static void main(String[] args) {
        System.out.println("=== Running Part A (Delegation) ===");
        PasswordProtector protector = new PasswordProtector();
        ProtectedDoor door = new ProtectedDoor();

        door.registerWith(protector, 2525);
        door.lock();
        door.unlock();
    }
}