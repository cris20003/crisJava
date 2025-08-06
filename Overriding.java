public class Overriding {
    public int sum(int a, int b) {
        int x = a + b;
        System.out.println("Overriding");
        return x;
    }
}

class B extends Overriding {
    public int sum(int a, int b) {
        int x = a + b;
        System.out.println("B");
        return x;
    }
}

     class M{
    public static void main(String[] args) {
        Overriding x = new Overriding();
        int y = x.sum(1, 2);
        System.out.println(y);

        B z = new B();
        int m = z.sum(2, 5);
        System.out.println(m);

        Overriding q = new B();
        int n = q.sum(10, 20);
        System.out.println(n);
    }
}
