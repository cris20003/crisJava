public class Reverse {
    public static void main(String[] args) {
        String text = "Hello World";
        int length = text.length();

        for (int index = length-1; index >= 0 ; index--){

         System.out.println(text.charAt(index));
        }   
    }
}
