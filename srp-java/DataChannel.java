
/**
 * Interface focusing on data transfer (SRP compliant).
 */
public interface DataChannel {

    /** Sends a single character. */
    public void send(char c);

    /** Receives a single character. */
    public char recv();
}