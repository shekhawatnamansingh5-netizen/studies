import java.util.Scanner;
public class javaprogramming11 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
    System.out.println("enter number");
    int a= sc.nextInt();
    switch(a)
    {
        case 1: System.out.print("samosa");break;
        case 2: System.out.print("burger");break;
        case 3: System.out.print("pizza");break;    
        case 4: System.out.print("pasta");break;
        default: System.out.print("invalid");
    }
    }
    
}
