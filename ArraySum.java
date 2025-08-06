class ArraySum {
public static void main(String[] args) 
{
int[] numbers = {3, 4, 5, 2, 5, 9, 3};

for (int i = 0; i < numbers.length-1; i++) {
for (int j = i + 1; j < numbers.length; j++) {
int first = numbers[i];
int second = numbers[j];
if (first + second == 7) 
{
 System.out.println("Indexes with sum 7:" + i + " and " + j);
 
}
}
}
}
}              
         
    

