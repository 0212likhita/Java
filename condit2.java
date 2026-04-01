import java.util.Scanner;
public class condit2 
{
        public static void main(String Args[])
        {
            System.out.println("Enter Marks");
            Scanner sc = new Scanner(System.in);
            int Marks = sc.nextInt();
            if(Marks>=90 && Marks<=100)
                System.out.println("Grade A");
            else if(Marks>=75 && Marks<=89)
                System.out.println("Grade B");
            else if(Marks>=60 && Marks<=74)
                System.out.println("Grade C");
            else if(Marks>=40 && Marks<=59)
                System.out.println("Grade D");
            else if(Marks<40)
                System.out.println("Fail");
            else
                System.out.println("Invalid");
            sc.close();
        }

}
