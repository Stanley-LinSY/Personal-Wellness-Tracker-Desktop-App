package application;

public class Session {
    private static int loggedInUserID;

    public static void setLoggedInUserID(int userID) {
        loggedInUserID = userID;
    }

    public static int getLoggedInUserID() {
        return loggedInUserID;
    }
}