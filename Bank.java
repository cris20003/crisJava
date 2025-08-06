import java.util.Scanner;

class Bank {
    private String username1 = "Cris";
    private int user1 = 1001;
    private int pass1 = 2001;
    private int balance1 = 10;
    private String username2 = "Aaron";
    private int user2 = 1002;
    private int pass2 = 2002;
    private int balance2 = 10000;

    private Scanner Details;

    public Bank(Scanner scanner) {
        this.Details = scanner;
    }


    public String getName1() {
        return username1;
    }

    public String getName2() {
        return username2;
    }

    public int getUser1() {
        return user1;
    }

    public int getUser2() {
        return user2;
    }

    public int getBal1() {
        return balance1;
    }

    public int getBal2() {
        return balance2;
    }

    public int getPas1() {
        return pass1;
    }

    public int getPas2() {
        return pass2;
    }

    public boolean switch1() {
        while (true) {
            System.out.println("1 - Credit");
            System.out.println("2 - Debit");
            System.out.println("3 - Balance");
            System.out.println("4 - Logout");
            System.out.println("5 - Exit");

            System.out.println("Enter your Option");
            int z = Details.nextInt();

            switch (z) {
                case 1:
                    System.out.println("Enter Your Amount");
                    int money1 = Details.nextInt();
                    balance1 = balance1 + money1;
                    System.out.println("Available Balance = " + balance1);
                    System.out.println("Credit Successful");
                    break;

                case 2:
                    System.out.println("Enter Your Amount");
                    int debit1 = Details.nextInt();
                    if (balance1 >= debit1) {
                        balance1 = balance1 - debit1;
                        System.out.println("Available Balance = " + balance1);
                        System.out.println("Debit Successful");
                    } else {
                        System.out.println("Insufficient Balance");
                        System.out.println("Available Balance = " + balance1);
                    }
                    break;

                case 3:
                    System.out.println("Available Balance = " + balance1);
                    break;

                case 4:
                    System.out.println("Logging out...");
                    return false;

                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Key or Operation");
                    break;
            }
        }
    }

    public boolean switch2() {
        while (true) {
            System.out.println("1 - Credit");
            System.out.println("2 - Debit");
            System.out.println("3 - Balance");
            System.out.println("4 - Logout");
            System.out.println("5 - Exit");

            System.out.println("Enter your Option");
            int z = Details.nextInt();

            switch (z) {
                case 1:
                    System.out.println("Enter Your Amount");
                    int money2 = Details.nextInt();
                    balance2 = balance2 + money2;
                    System.out.println("Available Balance = " + balance2);
                    System.out.println("Credit Successful");
                    break;

                case 2:
                    System.out.println("Enter Your Amount");
                    int debit2 = Details.nextInt();
                    if (balance2 >= debit2) {
                        balance2 = balance2 - debit2;
                        System.out.println("Available Balance = " + balance2);
                        System.out.println("Debit Successful");
                    } else {
                        System.out.println("Insufficient Balance");
                        System.out.println("Available Balance = " + balance2);
                    }
                    break;

                case 3:
                    System.out.println("Available Balance = " + balance2);
                    break;

                case 4:
                    System.out.println("Logging out...");
                    return false;

                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Key or Operation");
                    break;
            }
        }
    }
}
