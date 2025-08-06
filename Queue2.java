import java.util.*;

public class Queue2 {

    public void qfunct(){
        Deque <Integer> numbers = new ArrayDeque<>();

        numbers.offer(10);
        numbers.offer(5);
        numbers.offer(4);
        numbers.offer(2);
        numbers.offer(1);
        numbers.offer(9);



        for(int c: numbers){
            System.out.println(c);
        }
            
            }
    }
