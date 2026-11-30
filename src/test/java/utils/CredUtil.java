package utils;

import java.util.ArrayList;

public class CredUtil {
    static Credentials c1 = new Credentials("admin", "Admin@123");
    static Credentials c2 = new Credentials("manager", "Manager@123");
    static Credentials c3 = new Credentials("staff", "Staff@123");

    public static ArrayList<Credentials> getCredentials() {
        ArrayList<Credentials> credentials = new ArrayList<>();
        credentials.add(c1);
        credentials.add(c2);
        credentials.add(c3);

        return credentials;
    }

    public Credentials getAdmin() {
        return getCredentials().get(0);
    }

    public Credentials getManager() {
        return getCredentials().get(1);
    }

    public Credentials getStaff() {
        return getCredentials().get(2);
    }
}
