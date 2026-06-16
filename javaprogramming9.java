import java.util.Scanner;
public class javaprogramming9 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
    System.out.println("enter income"); 
    int a= sc.nextInt();
    if(a<500000)
    {
        System.out.print("0%tax");
    }
    else if(a>500000 && a<1000000)
    {
        System.out.print("20%tax");
    }
    else if(a>1000000)
    {
        System.out.print("30%tax");
    }
    else
    {
        System.out.print("invalid");
    }

}
}