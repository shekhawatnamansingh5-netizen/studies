import java.util.*;
public class javaprogramming16{
    public static void main(String[] args){
     int counter=1;
        do{
            System.out.println("hello world");
            counter++;
        }
        while(counter<=10);
        do{
            System.out.print("enter number");
            int i =sc.nextInt();

            if(i % 10 == 0){
            continue;
        }
        System.out.print(i);
    }
    while(true);
    for(int i=1;i<=50;i++){
        if(i%5==0){
            continue;
        }
            System.out.println(i);
    }
}}