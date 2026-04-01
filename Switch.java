import java.util.Scanner;
public class Switch
{
   public static void main(String Args[])
   {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first number");
    int a = sc.nextInt();
    System.out.println("Enter Second number");
    int b = sc.nextInt();
    System.out.println("Enter the Operator(+,-,/,*)");
    char operators = sc.next().charAt(0);
    int result;
    switch(operators)
    {
        case '+' :
            result=a+b;
            System.out.println(result);
            break;
        case '-' :
            result=a-b;
            System.out.println(result);
            break;
        case '/' :
            result=a/b;
            System.out.println(result);
            break;
        case '*' :
            result=a*b;
            System.out.println(result);
            break;
        default:
            System.out.println("Invalid");
    }
    sc.close();
   } 
}
