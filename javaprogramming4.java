import java.util.Scanner;
public class javaprogramming4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pi = 3.14f;
        double r= sc.nextInt();
        double area = pi * r * r;
        System.out.println(area);
    }
}