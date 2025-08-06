@FunctionalInterface
interface A{

    void show();
}



public class Test{
    public static void main(String[] args) {

        A obj = ()->
      {

        System.out.println("in show");
      };
        obj.show();
        
    }
}