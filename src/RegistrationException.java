/**
 * CS 18000 - Team Project
 * Registration Exception
 * Thrown when an error occurs during registering an account
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 9 November 2025
 */

public class RegistrationException extends Exception {
    public RegistrationException() {
        super();
    }

    public RegistrationException(String message) {
        super(message);
    }
}
