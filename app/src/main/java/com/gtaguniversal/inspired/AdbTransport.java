package com.gtaguniversal.inspired;

/** Transport boundary. Implement with a vetted Android Wireless Debugging ADB pairing library.
 * This project intentionally does not fake a successful pairing or run shell commands without a
 * verified authenticated transport.
 */
public interface AdbTransport {
    boolean isPaired();
    boolean isConnected();
    void pair(String host, int pairingPort, String sixDigitCode, Callback callback);
    void connect(String host, int connectPort, Callback callback);
    void execute(String command, Callback callback);
    interface Callback { void onResult(boolean success, String message); }
}
