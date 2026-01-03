import javax.swing.*;
import java.util.Scanner;

public class Main {
    public Users authUser;
    public static void main(String[] args) {

        String input = new Scanner(System.in).nextLine();

        switch (input) {
            case "login":
                login();
                break;
            case "signup":
                signUp();
                break;

        }

    }

    static boolean userContains(String username, String password) {
        return true;
    }

    static void login() {
        System.out.println("Please enter your username: ");
        String username = new Scanner(System.in).nextLine();
        System.out.println("Please enter your password: ");
        String password = new Scanner(System.in).nextLine();

        if (userContains(username, password)){
            System.out.println("Welcome " + username);
        }else {
            System.out.println("Invalid username or password");
            System.out.println("Please try again");
        }

    }

    static void signUp() {
        String username = new Scanner(System.in).nextLine();
    }

}