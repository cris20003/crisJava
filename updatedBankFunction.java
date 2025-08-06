import java.util.Scanner;

class cris extends Exception {
    cris(String m) {
        super(m);
    }

    public void myException(String m) {
    }
}

public class main {
    public static void main(String args[]) {
        Scanner Details = new Scanner(System.in);
        Bank bank = new Bank(Details);

        while (true) {
            System.out.println("Enter Your UserID");
            int x = Details.nextInt();
            System.out.println("Enter Your Password");
            int y = Details.nextInt();

            if (x == bank.getUser1() || x == bank.getUser2()) {
                if (x == bank.getUser1() && y == bank.getPas1()) {
                    System.out.println("Welcome " + bank.getName1());
                    if (!bank.switch1()) continue;
                } else if (x == bank.getUser2() && y == bank.getPas2()) {
                    System.out.println("Welcome " + bank.getName2());
                    if (!bank.switch2()) continue;
                } else {
                    System.out.println("UserID & Password do not Match");
                }
            } else {
                System.out.println("Invalid user Id or Password");
            }
        }
    }
}
