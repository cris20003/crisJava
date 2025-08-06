import java.util.Scanner;
public class Palindrome{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Type a Word");
    String a = sc.next();
    String reverse = "";

    for(int index = a.length() -1; index >=0; index --){
    reverse += a.charAt(index);
    }
    if (a.equals(reverse)){
        System.out.println("it is a palindrome");
    }else{
        System.out.println("not a palindrome");

    }
    }
    
    }



