public class Account {
    private String website;
    private String username;
    private String encryptedPassword;

    public Account(String website, String username, String encryptedPassword) {
        this.website = website;
        this.username = username;
        this.encryptedPassword = encryptedPassword;
    }

    public String getWebsite() {
        return website;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    @Override
    public String toString() {
        return website + "," + username + "," + encryptedPassword;
    }

    public static Account fromString(String data) {
        String[] arr = data.split(",");
        return new Account(arr[0], arr[1], arr[2]);
    }
}
