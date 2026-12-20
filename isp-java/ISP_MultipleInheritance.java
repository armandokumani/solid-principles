import java.util.Scanner;


interface PasswordClientB {
    void alarm();
    void setMyProtector(PasswordProtectorB theProtector);
}

interface DoorB {
    void lock();
    void unlock();
}



class PasswordProtectorB {
    private int safeNumber;
    private PasswordClientB myClient;

    public void register(int code, PasswordClientB client) {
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



class ProtectedDoorB implements DoorB, PasswordClientB {
    private boolean locked;
    private PasswordProtectorB myProtector;

    @Override
    public void lock() {
        locked = true;
        System.out.println("Door locked.");
    }

    @Override
    public void unlock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter code (Part B - Multiple Inheritance): ");
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            // We can access protector directly because we ARE the client
            if (myProtector != null) {
                myProtector.check(number);
            }
        }
    }

    @Override
    public void alarm() {
        System.out.println("ALARM: Intruder detected! (Part B Implementation)");
    }

    @Override
    public void setMyProtector(PasswordProtectorB theProtector) {
        this.myProtector = theProtector;
    }
}


public class ISP_MultipleInheritance {
    public static void main(String[] args) {
        System.out.println("=== Running Part B (Multiple Inheritance) ===");
        PasswordProtectorB protector = new PasswordProtectorB();
        ProtectedDoorB door = new ProtectedDoorB();


        protector.register(2525, door);
        door.lock();
        door.unlock();
    }
}