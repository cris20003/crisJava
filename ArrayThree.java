public class ArrayThree{
    public static void main(String[] args) {
        int[] values = {10, 15, 5, 0, 5, 12};

        for (int i = 0; i < values.length - 1; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (values[i] > values[j]) {
                
                    int temp = values[i];
                    values[i] = values[j];
                    values[j] = temp;
                }
            }
        }
        
    
        if (values[0] == values[values.length - 1]) {
            System.out.println(-1); 
        } else {
            
            System.out.println("The largest number is: " + values[values.length - 1]);
        }
    }
}

