import java.util.Scanner;
public class Array3 {
    public static void main(String Args[])
    {   
        System.out.println("Enter The Size of Array");
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int numbers[]=new int[size];
        
        System.out.println("Enter the Elements of Array:");
        for(int i=0;i<numbers.length;i++){
            numbers[i]=sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i=0;i<numbers.length;i++){
            if(numbers[i]<min){
                min = numbers[i];
            }

            if(numbers[i]>max){
                max = numbers[i];
            }
        }

        System.out.println("Minimum Number is " + min);
        System.out.println("Maximum Number is "+ max);

    }
}
