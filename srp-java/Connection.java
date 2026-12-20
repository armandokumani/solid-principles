
/**
 * Interface focusing on connection management (SRP compliant).
 */
public interface Connection {

    /** Connects to a phone number. */
    public void dial(String pno);

    /** Terminates the connection. */
    public void hangup();
}