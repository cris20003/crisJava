import java.util.Scanner;

class cris extends Exception {
    cris(String m) {
        super(m);
    }

    public void myException(String m) {
    }
}

public class BankFunction {
    public static void main(String args[]) {
        Bank username = new Bank();
        String name1 = username.getName1();
        String name2 = username.getName2();

        Bank userId = new Bank();
        int id1 = userId.getUser1();
        int id2 = userId.getUser2();

        Bank balance = new Bank();
        int bal1 = balance.getBal1();
        int bal2 = balance.getBal2();

        Bank password = new Bank();
        int pas1 = password.getPas1();
        int pas2 = password.getPas2();

        Scanner Details = new Scanner(System.in);
        System.out.println(" Enter Your UserID ");
        int x = Details.nextInt();
        System.out.println(" Enter Your Password ");
        int y = Details.nextInt();

        if (x == id1 || x == id2) {
            if (x == id1 && y == pas1) {
                System.out.println(" Welcome " + name1);
            } else if (x == id2 && y == pas2) {
                System.out.println(" Welcome " + name2);
            } else if ((x == id1 && y == pas2) || (x == id2 && y == pas1)) {
                System.out.println(" UserID & Password do not Match ");
            }

            System.out.println(" 1 - Credit ");
            System.out.println(" 2 - Debit");
            System.out.println(" 3 - Balance ");

            System.out.println(" Enter your Option ");

            if (x == id1) {
                Bank method1 = new Bank();
                method1.switch1();
            }

            if (x == id2) {
                Bank method2 = new Bank();
                method2.switch2();
            }
        } else {
            System.out.println("Invalid user Id or Password");
        }
    }
}
