package reusables;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ReusableAsserts {
    public void fetchedUserData(String userName, String userEmail, String userAge) {
        assertNotNull(userName, "User Name must not be null.");
        assertFalse(userName.trim().isEmpty(), "User Name must not be Empty.");
        assertNotNull(userEmail, "User Email must not be null.");
        assertFalse(userEmail.trim().isEmpty(), "User Email must not be Empty.");
        assertNotNull(userAge, "User Age must not be null.");
        assertFalse(userAge.trim().isEmpty(), "User Age must not be Empty.");
    }
}
