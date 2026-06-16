import java.util.*;
public class javaprogramming18 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n,num;
        int evensum=0, oddsum=0;
        n=sc.nextInt();
        System.out.println("enter  the numbers");
        for(int i=0;i<n;i++){
            num=sc.nextInt();
            if(num%2==0){
                evensum+=num;
            }
            else{
                oddsum+=num;
            }}
            System.out.println("sum of even numbers is "+ evensum);
            System.out.println("sum of odd numbers is "+ oddsum);
            
        }

    }
