public class User {

    protected int userId;
    protected String name;
    protected String mobile;
    protected String email;
    protected String address;
    protected String username;
    protected String password;

    public User() {
    }

    public User(int userId, String name, String mobile, String email,
                String address, String username, String password) {

        this.userId = userId;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.address = address;
        this.username = username;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getMobile() {
        return mobile;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void displayProfile() {

        System.out.println("User ID   : " + userId);
        System.out.println("Name      : " + name);
        System.out.println("Mobile    : " + mobile);
        System.out.println("Email     : " + email);
        System.out.println("Address   : " + address);
    }
}