public class AdminLogin {
    private final String adminUsername = "Admin";
    private final String adminPassword = "Denmark@1234";

    public boolean login(String username, String password) {
        return username.equals(adminUsername) && password.equals(adminPassword);
    }
}
