// ModemImplementation.java
/**
 * Concrete class implementing the SRP-compliant interfaces.
 */
public class ModemImplementation implements Connection, DataChannel {

    // Concrete state (F=1)
    private boolean isConnected = false;

    // Connection Methods (M=4: dial, hangup, send, recv)
    @Override
    public void dial(String pno) {
        System.out.println("Modem dialing: " + pno);
        isConnected = true;
    }

    @Override
    public void hangup() {
        System.out.println("Modem hanging up.");
        isConnected = false;
    }

    // Data Transfer Methods
    @Override
    public void send(char c) {
        if (isConnected) {
            System.out.println("Sending char: " + c);
        } else {
            System.out.println("Cannot send. Not connected.");
        }
    }

    @Override
    public char recv() {
        if (isConnected) {
            System.out.println("Receiving dummy char 'A'.");
            return 'A';
        }
        return '\0';
    }
}
