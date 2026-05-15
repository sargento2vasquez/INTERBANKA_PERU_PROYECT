package model;

public class LoginAttempt {

    private String ipAddress;
    private String username;
    private boolean success;

    public LoginAttempt(
        String ipAddress,
        String username,
        boolean success
    ){

        this.ipAddress = ipAddress;
        this.username = username;
        this.success = success;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getUsername() {
        return username;
    }

    public boolean isSuccess() {
        return success;
    }
}