public class User {

    private String username;
    private String password;

    // Encapsulation

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    // Login

    public boolean login(String username, String password) {
        if (username.equals("tuffy") && password.equals("deep")) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Username or Password!");
            return false;
        }
    }

    // Registration

    public boolean register(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return true;
    }

    // Logout

    public boolean logout() {
        System.out.println("Logout Successful!");
        return true;
    }
}