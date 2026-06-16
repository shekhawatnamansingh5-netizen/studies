import java.util.*;
public class javafunctions1 {
    public static int calculatesum(int a, int b){
        int sum = a+b ;
        System.out.println("the sum is "   +sum);
        return sum;

    }    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
        int b = sc.nextInt();
        calculatesum(a,b);
        // 
        
    }
    
}

