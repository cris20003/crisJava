import java.util.Stack;

public class First {
    public static void main(String[] args) {
        String s = "{{([])}{}}";
        System.out.println(stackCh(s));
    }

    public static boolean stackCh(String s){

        Stack<String> stack = new Stack<>();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='{' ||s.charAt(i)=='(' ||s.charAt(i)=='['  ){
                stack.push(String.valueOf(s.charAt(i)));
            }else stack.pop();
        }
        return stack.isEmpty();
    }
}
