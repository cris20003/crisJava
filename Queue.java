import java.util.PriorityQueue;

public class Queue {

    public void qfunct(){
        PriorityQueue <Integer> numbers = new PriorityQueue<>();

        numbers.offer(10);
        numbers.offer(5);
        numbers.offer(4);
        numbers.offer(2);
        numbers.offer(1);
        numbers.offer(9);


            while(numbers.peek()!=null){
                int v = numbers.poll();
                System.out.println(v);
            }
    }
}