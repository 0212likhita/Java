import java.util.Scanner;
    public class condit {
        public static void main(String args[])
        {
            Scanner sc= new Scanner(System.in);
            int a = sc.nextInt();
            if(a%2==0)
            {
                System.out.print("Enetered number is even");
            }
            else
                System.out.print("Entered Number is odd");
            sc.close();
        }
    }
