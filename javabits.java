import java.util.*;
public class javabits{
    public static void evenorodd(int n){
        int bitmask=1;
        if((n & bitmask)==0){
            System.out.println("even number");
        }
        else{
            System.out.println("odd number");   



        }
    }
    public static int getithbit(int n, int i){
        int bitmask= 1<<i;
        if((n&bitmask)==0){
            return 0;

        }
        else{
            return 1;

        }
    }
    public static int clearithbit(int n,int i){
        int bitmask=~(1<<i);
        return n&bitmask;

    }
    public static int setithbit(int n, int i){
        int bitmask=1<<i;
        return n|bitmask;
    }
    public static int updateithbit(int n, int i, int newbit){
        if(newbit==0){
            return clearithbit(n,i);

        }
        else{
            return setithbit(n,i);
        }
    }
    public static int clearlastibits(int n, int i){
        int bitmask=~0<<i;
        return n & bitmask;
    }
    public static int clearmostsignificantbits(int n, int i){
        int bitmask=(1<<i)-1;
        return n & bitmask;
    }
    public static int countsetbits(int n){
        int count=0;
        while(n>0){
            if((n & 1)==1){
                count++;
            }
            n=n>>1;
        }
        return count;
    }
    public static void main(String[] args){
       
       System.out.println( countsetbits(10));
    }}


