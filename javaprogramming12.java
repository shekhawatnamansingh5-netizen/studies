import java.util.Scanner;
public class javaprogramming12 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
    System.out.println("ENTER A");
    int a= sc.nextInt();
    System.out.println("ENTER B");
    int b= sc.nextInt();
    System.out.println("ENTER OPERATOR");
    char operator= sc.next().charAt(0);
    switch(operator)
    {
        case '+': System.out.print(a+b);break;
        case '-': System.out.print(a-b);break;
        case '*': System.out.print(a*b);break;    
        case '/': System.out.print(a/b);break;
        default: System.out.print("invalid");}
    }
    
}
