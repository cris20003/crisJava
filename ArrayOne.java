public class ArrayOne {

    public static void main(String[] args) {
        int[] numbers = {0,1,2,3,4,5};
        int largestNo = numbers[0];

        for(int i =1; i < numbers.length;i++){
            if (numbers[i] > largestNo)
            {
                largestNo = numbers[i];
            }
           }
   
           System.out.println("the biggest no is:" + largestNo);
        }

}
