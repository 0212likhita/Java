import java.util.*;
public class Array2{
    public static void main(String Args[]){
        int numbers[]={1,2,3,4,5};
        int x = 4;
        for(int i=0;i<numbers.length;i++){
            if(x==i){
                System.out.println("x is found at "+i);
            }
        }
    }
}