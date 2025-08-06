import java.util.Scanner;

public class BankSystem {

    private static String name1 = "Anish";
    private static int user1 = 1001;
    private static int balance1 = 1500;
    private static int password1 = 1500;

    private static String name2 = "Cris";
    private static int user2 = 1002;
    private static int balance2 = 10000;
    private static int password2 = 3501;

    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        int userId = authenticateUser(sr);
        if (userId != -1) {
            displayOptions(sr, userId);
        } else {
            System.out.println("No matches found for User ID and password.");
        }

        
        sr.close();
    }

    private static int authenticateUser(Scanner sr) {
        System.out.println("Enter your User ID:");
        int userId = sr.nextInt();

        System.out.println("Enter your password:");
        int password = sr.nextInt();

        if (userId == user1 && password == password1) {
            System.out.println("Welcome " + name1);
            return user1;
        } else if (userId == user2 && password == password2) {
            System.out.println("Welcome " + name2);
            return user2;
        } else {
            return -1;
        }
    }

    private static void displayOptions(Scanner sr, int userId) {
        System.out.println("Enter option: 1 for credit, 2 for debit, 3 to show balance");
        int num = sr.nextInt();

        switch (num) {
            case 1:
                creditBalance(sr, userId);
                break;
            case 2:
                debitBalance(sr, userId);
                break;
            case 3:
                showBalance(userId);
                break;
            default:
                System.out.println("Invalid option selected.");
        }
    }

    private static void creditBalance(Scanner sr, int userId) {
        System.out.println("Enter the amount to credit:");
        int credit = sr.nextInt();

        if (userId == user1) {
            balance1 += credit;
            System.out.println("Credit successful. Updated balance: " + balance1);
        } else if (userId == user2) {
            balance2 += credit;
            System.out.println("Credit successful. Updated balance: " + balance2);
        }
    }

    private static void debitBalance(Scanner sr, int userId) {
        System.out.println("Enter the amount to debit:");
        int debit = sr.nextInt();

        if (userId == user1) {
            if (debit <= balance1) {
                balance1 -= debit;
                System.out.println("Debit successful. Updated balance: " + balance1);
            } else {
                System.out.println("Debit failed. Low balance.");
            }
        } else if (userId == user2) {
            if (debit <= balance2) {
                balance2 -= debit;
                System.out.println("Debit successful. Updated balance: " + balance2);
            } else {
                System.out.println("Debit failed. Low balance.");
            }
        }
    }

    private static void showBalance(int userId) {
        if (userId == user1) {
            System.out.println("Current balance: " + balance1);
        } else if (userId == user2) {
            System.out.println("Current balance: " + balance2);
        }
    }
}
