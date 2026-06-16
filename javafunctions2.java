import java.util.*;
public class javafunctions2 {
      
public static int factorial(int n){
    int f=1;
    for(int i=1;i<=n;i++){
        f=f*i;
    }
    return f;}
    public static int binecoff(int n, int r){
        int a = factorial(n);
        int b = factorial(r);
        int c = factorial(n-r);
        int d = a/(c*b);
        return d;
    }
public static void main (String[] args){
        System.out.print(binecoff(5,2));
}}       