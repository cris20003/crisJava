

public class Same {
    public static void main(String[] args) {
        int[] numbers = {10, 10, 10, 10, 10};
        boolean same = true;
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] != numbers[0]) {
                same = false;
            }
        }
        System.out.println(same ? -1 : "not same");
    }
}
