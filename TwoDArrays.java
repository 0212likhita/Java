import java.util.*;
public class TwoDArrays {
    public static void main (String args[]){
        System.out.println("Enter number of Rows and columns of Matrix:");
        Scanner sc= new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] numbers=new int[rows][cols];
        System.out.println("Enter the elements of matrix: ");
        for (int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                numbers[i][j]=sc.nextInt();
            }
        }
        System.out.println("Transpose of the matrix is: ");
        for(int j=0;j<cols;j++){
            for (int i=0;i<rows;i++){
                System.out.print(numbers[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}
