import java.util.Scanner;

public class Customer extends User {

    public Customer() {
    }

    public Customer(int userId, String name, String mobile,
                    String email, String address,
                    String username, String password) {

        super(userId, name, mobile, email, address, username, password);
    }

    public void register() {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== CUSTOMER REGISTRATION ==========");

        System.out.print("Enter Customer ID : ");
        userId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        name = sc.nextLine();

        System.out.print("Enter Mobile : ");
        mobile = sc.nextLine();

        System.out.print("Enter Email : ");
        email = sc.nextLine();

        System.out.print("Enter Address : ");
        address = sc.nextLine();

        System.out.print("Create Username : ");
        username = sc.nextLine();

        System.out.print("Create Password : ");
        password = sc.nextLine();

        System.out.println();
        System.out.println("Registration Successful");
    }

    public boolean login(String uname, String pass) {

        if (username.equals(uname) && password.equals(pass)) {

            System.out.println("Login Successful");
            return true;
        }

        System.out.println("Invalid Username or Password");
        return false;
    }

    public void customerMenu() {

        System.out.println();
        System.out.println("========== CUSTOMER MENU ==========");
        System.out.println("1. View Products");
        System.out.println("2. Order Product");
        System.out.println("3. Track Order");
        System.out.println("4. Logout");
    }
}