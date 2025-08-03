package k;

public class UserInfo {
    private String name;
    private String userID;

    // Constructor
    public UserInfo(String name) {
        this.name = name;
        this.userID = generateUserID(name);
    }

	// Getters
    public String getName() { return name; }
    public String getUserID() { return userID; }

    // Generate user ID
    private String generateUserID(String name) {
        String[] parts = name.trim().split(" ");
        if (parts.length >= 2) {
            return parts[0].charAt(0) + " " + parts[parts.length - 1];
        }
        return "guest";
    }

    // toString method
    @Override
    public String toString() {
        return "User Name: " + name + "\nUser ID: " + userID;
    }
}
