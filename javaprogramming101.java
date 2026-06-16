/*import java.util.*;
public class javaprogramming101 {
    public static int sum(int a, int b){
        return a+b;
    }
    public static float sum(float a, float b){
        return a+b;}
    public static void main (String[] args){
        System.out.println("the sum of two numbers is "+sum(5,6));
        System.out.print("the sum of two numbers is "+sum(4.3f,5.7f));
    }
    
}
public static boolean isprime(int n){
    boolean isprime=true;
for(int i=2; i<=Math.sqrt(n); i++){
    if(n%i==0){
        isprime=false;
        break;
    }
}return isprime;}

public static void primeinrange(int n){
    for(int i=2; i<=n; i++){
        if( isprime (i)){
            System.out.print(i + "  ");
        }
    }
        System.out.println();
    }
    public static void main(String [] args){
        primeinrange(10000000);
    }
}
public static boolean isprime(int n){
    if(n==2){
        return true;}
        for(int i=2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }}
            return true;
        }
        public static void main(String [] args){
            System.out.println(isprime(156));
        }}
        import java.util.*;
    public class javaprogramming101{
        public static void main(String[] args){
            int marks;
            Scanner sc = new Scanner(System.in);
            System.out.println("enter marks");
            marks = sc.nextInt();
            String reportcard= (marks>=33)? "pass" : "fail";
            System.out.println(reportcard);
        }}
            
            
            Scanner sc = new Scanner(System.in);
            System.out.println("enter income");
        int a =sc.nextInt();
        if(a<=500000){
            System.out.println("0% tax");
        }
        else if(a>500000 && a<=1000000){
            float tax = (float)(a*0.2);
            System.out.println("the tax is " + tax);
        }
        else if(a>1000000){
            float tax = (float)(a*0.3);
            System.out.println("the tax is " + tax);
        }
        else{
            System.out.println("invalid income");
        
        }
        }}


            float b = a*a;
            System.out.println("the area of square is " + b);
           
import java.util.*;
public class javaprogramming101{    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value of a ");
        int a =sc.nextInt();
        System.out.println("enter value of b ");
        int b =sc.nextInt();
        System.out.println("enter operator");
        char op = sc.next().charAt(0);
        switch (op) {
            case '+' : System.out.println(a+b) ; break;
            case '-' : System.out.println(a-b) ; break;
            case '*' : System.out.println(a*b) ; break; 
            case '/' : System.out.println(a/b) ; break;
            case '%' : System.out.println(a%b) ; break;
            default : System.out.println("invalid operator") ;}
        }}
import java.util.*;
public class javaprogramming101{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    System.out.println("enter the value of a ");
    int a = sc.nextInt();
    System.out.println("enter thr value of b");
    int b = sc.nextInt();
    System.out.println("enter operator");
    char  op = sc.next().charAt(0);
    switch(op){
        case '+': System.out.println(a+b); break;
        case '-': System.out.println(a-b); break;   
        case '*': System.out.println(a*b); break;
        case '/': System.out.println(a/b); break;
        case '%': System.out.println(a%b); break;
        default: System.out.println("invalid operator");
    }}}
import java.util.*;
public class javaprogramming101{
public static void main(String args[]){
    int range=100;
    int counter=1;
    while(counter<range){
        System.out.println(counter);
        counter++;
    }
}}
  
 
 import java.util.*;
 public class javaprogramming101{
 public static void main(String[] args){
    for(int i=1; i<=4; i++){
        for(int j=1; j<=1; j++){
            System.out.println("*****");


        }
    }


    }   }

import java.util.*;
public class javaprogramming101{
    public static void bintodec(int binnum){
        int mynum= binnum;
        int decnum=0;
        int pow=0;
        while(binnum>0){
            int lastdigit= binnum % 10;
            decnum = decnum + (lastdigit * (int)Math.pow(2,pow));
            pow++;
            binnum =binnum/10;
        }
        System.out.println("the decimal value of " + mynum + " is " + decnum);
    }
public static void main(String args[]){
    bintodec(10);
}}

import java.util.*;
public class javaprogramming101{
    public static void bintodec(int binnum){
        int mynum=binnum;
        int decnum=0;
        int pow=0;
        while(binnum>0){
            int lastdigit= binnum%10;
            decnum=decnum+(lastdigit*(int)Math.pow(2,pow));
            pow++;
            binnum=binnum/10;
        }
        System.out.println("the decimal value of "  + mynum + " is " +  decnum);
        }
        public static void main(String ars[]){
            bintodec(1010);

        }

    }
    import java.util.*;
    public class javaprogramming101{
        public static void bintodec(int binnum){
            int mynum = binnum;
            int decnum=0;
            int pow=0;
            while(binnum>0){
                int lastdigit= binnum % 10;
                decnum = decnum+(lastdigit * (int)Math.pow(2,pow));
                pow++;
                binnum=binnum/10;
            }
            System.out.println("the decimal value of " + mynum + " is " + decnum);
        }
        public static void main(String args[]){
            bintodec(101);

        }
    }
import java.util.*;
public class javaprogramming101{
    public static void dectobin(int decnum){
        int mynum= decnum;
        int pow = 0;
        int binnum=0;
        while(decnum>0){
            int rem = decnum % 2;
            binnum = binnum + (rem * (int)Math.pow(10,pow));
            pow++;
            decnum=decnum/2;

        }
        System.out.println("the binary number of " + mynum + " is "  +  binnum );
    }    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        dectobin(5);}

    }

import java.util.*;
public class javaprogramming101 {
    public static void update(int marks[]){
    for(int i=0;i<marks.length;i++ ){
        marks[i]= marks[i]+1;

    }
    }
    public static void main(String args[]){
        int marks[]={97,98,99};
        update(marks);
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]+ " ");


        }
        System.out.println();
    }
}/* 
import java.util.*;
public class javaprogramming101{
    public static int linearsearch(int number[],int key){
        for(int i=0; i<number.length;i++){
            if(number[i]==key){
                return i;
            }

            }
            return -1;

        }
        public static void main(String[] args){
            int number[]={2,4,6,8,10,12,14,16};
            int key=10;
            int index=linearsearch(number,key);
            if(index==-1){
                System.out.print("not found");

        }
        else{
            System.out.print("key is at the index " + index);
        }


    }
}/* 
import java.util.*;
public class javaprogramming101{
    public static int getlargest(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0; i<numbers.length;i++){
        if(largest<numbers[i]){
            largest = numbers[i];
        }}
        return largest;}
        public static void main(String args[]){
            int numbers[]={1,2,6,3,5};
            System.out.println("largest value is:" + getlargest(numbers));
        


        }
        
}
import java.util.*;
public class javaprogramming101{
    public static void reverse(int numbers[]){
        int first=0,
        last=numbers.length-1;
        while(first<last){
            int temp=numbers[last];
            numbers[last]=numbers[first];

            numbers[first]=temp;
            first++;
            last--;
        }

    }
    public static void main(String[] args){
        int numbers[] = {2,4,6,8,10};
        reverse(numbers);
        for(int i=0;i<numbers.length;i++){
            System.out.print(" " +numbers[i]);
 }
        System.out.println();
    }
}/*
import java.util.*;
public class javaprogramming101{
    public static void reverse(int numbers[]){
        int first=0;
      int   last= numbers.length-1;
         while(last>first){
            int temp= numbers[last];
            numbers[last]=numbers[first];
            numbers[first]=temp;
            first++;
            last--;


         }

    }
    public static void main(String args[]){
        int numbers[]= {2,4,6,8,10};
        reverse(numbers);
        for(int i=0; i<numbers.length; i++){
            System.out.print(" "+ numbers[i]);

        }
        System.out.println();
    }
} *import java.util.*;
 public class javaprogramming101{
    public static int binarysearch(int numbers[], int key){
        int start =0;
        int end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
            
        }
        return -1;

            }
            public static void main(String[] args){
                int numbers[]={2,4,6,8,10,12,14};
                int key=14;
                System.out.print("the number is at index " + binarysearch(numbers,key));

            }}

import java.util.*;
public class javaprogramming101{
    public static int getlargest(int numbers[]){
        int smallest= Integer.MAX_VALUE;
        for(int i=0;i<numbers.length;i++){
            if(smallest>numbers[i]){
                smallest=numbers[i];
            }}
            return smallest;


            }

        
    public static void main(String[] args){
        
       Scanner sc= new Scanner(System.in);
       int numbers[]= new int[5];
         System.out.println("enter 5 numbers");
        for(int i=0;i<numbers.length;i++){
            numbers[i]=sc.nextInt();}

        System.out.println("smallest value is: " + getlargest(numbers));}
    }
   import java.util.*;
   public class javaprogramming101{
    public static void printmaxsubarrayssum(int numbers[]){
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;
        int prefix[]=new int[numbers.length];
        prefix[0]=numbers[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+numbers[i];
        }
        for(int i=0;i<numbers.length;i++){
            int start=i;
            for(int j=i; j<numbers.length;j++){
                int end=j;
                currsum=start==0? prefix[end]: prefix[end]-prefix[start-1];
            


                
                if(maxsum<currsum){
                    maxsum=currsum;
                }}
            }
            System.out.println("the maximum subarray sum is " + maxsum);
            
        }
        public static void kadanes(int numbers[]){
            int ms=Integer.MIN_VALUE;
            int cs=0;
            for(int i=0;i<numbers.length;i++){
                cs= cs+numbers[i];
                if(cs<0){
                    cs=0;
                }
                ms=Math.max(cs,ms);
            }
            System.out.println("our max subarray sum is " + ms);
        }

            
        
        public static void main(String[] args){
            int numbers[]={2,4,6,8,10};
            kadanes(numbers);
            

        }}
       import java.util.*;
       public class javaprogramming101{
        public static int trappedwater(int height[]){
            int n= height.length;
            int leftmax[]=new int[n];
            leftmax[0]=height[0];
            for(int i=1;i<n;i++){
                leftmax[i]=Math.max(height[i],leftmax[i-1]);

            }
            int rightmax[]=new int[n];
            rightmax[n-1]=height[n-1];
            for(int i=n-2;i>=0;i--){
                rightmax[i]=Math.max(height[i],rightmax[i+1]);

            }
            int trapwater=0;
            for(int i=0;i<n;i++){
                int waterlevel=Math.min(leftmax[i],rightmax[i]);
                trapwater+=waterlevel-height[i];

            }
            return trapwater;


        }
        public static void main(String[] args){
            int height[]={6,2,3,0,5,7,0};
            System.out.println("the total trapped water is " + trappedwater(height));

        }
       }
      import java.util.*;
      public class javaprogramming101{
public static int trappedwater(int height[]){
    int n= height.length;
    int leftmax[]=new int[n];
    leftmax[0]=height[0];
    for(int i=1;i<n;i++){
    leftmax[i]=Math.max(height[i],leftmax[i-1]);
    }
    int rightmax[]=new int[n];
    rightmax[n-1]=height[n-1];
    for(int i=n-2;i>=0;i--){
    rightmax[i]=Math.max(height[i],rightmax[i+1]);
    }
    int trapwater=0;
    for(int i=0;i<n;i++){
    int waterlevel=Math.min(leftmax[i],rightmax[i]);
    trapwater+=waterlevel-height[i];}
        return trapwater;}
    public static void main(String[] args){
        int height[]={4,2,0,6,3,2,5};
        System.out.println("the total trapped water is "  +  trappedwater(height));

    }
}

import java.util.*;
public class javaprogramming101{
    public static void bubblesortted(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0; j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " "  );
            System.out.println();
        }}
        public static void main(String[] args){
            int arr[]={1,2,3,7,4,5};
            bubblesortted(arr);
            printarr(arr);
        }}
import java.util.*;
public class javaprogramming101{
    public static void selectionsort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minpos=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[minpos]>arr[j]){
                    minpos=j;
                }}
                int temp=arr[minpos];
                arr[minpos]=arr[i];
                arr[i]=temp;


            }

        }
        public static void printarr(int arr[]){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i] + " ");


            }
            
        }
        public static void insertionsort(int arr[]){
            for(int i=1 ;i<arr.length;i++){
                int curr=arr[i];
                int prev=i-1;
                while(prev>=0&&arr[prev]>curr){
                    arr[prev+1]=arr[prev];
                    prev--;

                }
                arr[prev+1]=curr;
            }}
public static void countingsort(int arr[]){
    int largest=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        largest=Math.max(largest,arr[i]);
        }
        
        int count[]=new int[largest+1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int j=0;
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }

        }
    }

        public static void main(String[] args){
            int arr[]={5,4,1,3,2,};
            countingsort(arr);
            printarr(arr);

        }
    }
import java.util.*;
public class javaprogramming101{
    public static void merge(int arr[], int si, int mid, int ei){
        int temp[]= new int[ei - si + 1];
        int i=si;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k]=arr[i];
            i++;
            k++;
        }
        while(j<=ei){
            temp[k]=arr[j];
            j++;
            k++;
        }
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i]=temp[k];
        }
    } public static void mergesort(int arr[], int si, int ei){
        if(si>=ei){
            return;
        }
        int mid= si + (ei - si)/2;
        mergesort(arr, si, mid);
        mergesort(arr, mid+1, ei);
        merge(arr, si, mid, ei);
    }
    public static void main(String[] args){
        int arr[]={5,4,3,2,1};
        mergesort(arr, 0, arr.length-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
     import java.util.*;
     public class javaprogramming101{
        public static void findmax(int matrix[][], int max){
             max=Integer.MIN_VALUE;
            for(int i=0;i<matrix.length;i++){
            
            
                for(int j=0;j<matrix[0].length;j++){
                    if(matrix[i][j]>max){
                        max=matrix[i][j];
                        


                        System.out.println("max found at "  + max);
                        
                    }
                }
            } System.out.println();
        
            
        }
        public static void main(String[] args){
            int matrix[][]=new int[3][3];
            Scanner sc=new Scanner(System.in);
            for(int i=0; i<matrix.length;i++){
                for(int j=0;j<matrix[0].length;j++){
                    matrix[i][j]=sc.nextInt();

                }
            }
            for(int i=0; i<matrix.length;i++){
                for(int j=0;j<matrix[0].length;j++){
                    System.out.print(matrix[i][j] + " ");

                }
                System.out.println();
            } findmax(matrix , Integer.MIN_VALUE);
        } 
     }   
 import java.util.*;
 public class javaprogramming101{
    public static void spiralmatrix(int matrix[][]){
        int sr=0;
    int er=matrix.length-1;
int sc=0;
int ec=matrix[0].length-1;
while(sr<=er&&sc<=ec){
    //top
    for(int j=sc;j<ec;j++){
        System.out.print(matrix[sr][j]+ " ");

    }
    //right
    for(int i=sr+1;i<=er;i++){
        System.out.print(matrix[i][ec]+ " ");
    }
    //bottom
    for(int j=ec-1;j>=sc;j--){
        if(sr==er){
            break;
        }
        System.out.print(matrix[er][j]+ " ");

    }
    //left
    for(int i=er-1;i>sr+1;i--){
        if(sc==ec){
            break;

        }
        System.out.print(matrix[i][sc]+ " ");
    }
    sr++;
    sc++;
    er--;
    ec--;

} }
public static void main(String[] args){
    int matrix[][]={{1,2,3,4},
                    {5,6,7,8},
                    {9,10,11,12},
                    {13,14,15,16}};
    spiralmatrix(matrix);
}}
import java.util.*;
public class javaprogramming101{
    public static boolean staircasesearch(int matrix[][],int key){
     int row=0;
     int col=matrix[0].length-1;
     while(row<matrix.length && col>=0){
       if(matrix[row][col]==key){
        System.out.println("key found at (" + row + "," + col + " ) ");
        return true;}
        else if(key<matrix[row][col]){
            col--;

        
        }
        else{
            row++;

        }


        }
       
       System.out.println("key not found");
    return false;}
    public static void main(String[] args){
        int matric[][]={{10,20,30,40},
                        {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};
                        int key=33;
                        System.out.println(staircasesearch(matric,key));
    }
     }    
    
import java.util.*;
public class javaprogramming101{
    public static boolean staircasesearch(int matrix[][],int key){
        int row=0;
        int col=matrix[0].length-1;
        while(row<matrix.length && col>=0){
            if(matrix[row][col]==key){
                System.out.println("found key at" + "(" + row + "," + col + ")");
                return true;
            }
            else if(key<matrix[row][col]){
                col--;
            }
            else{
                row++;
            }

            }
            System.out.println("key not found");
            return false;
            }
            public static void main(String []args){
            int matrix[][]={{10,20,30,40,},
                        {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};
                        int key=29;
                        System.out.println(staircasesearch(matrix,key));
        }
    }
   import java.util.*;
   public class javaprogramming101{
    public static void main(String[] args){
        char arr[]={'a','b','c','d','e'};
        String str= "abcde";
        String str2= new String("xyz");
        Scanner sc= new Scanner(System.in);
        String name;
        name=sc.nextLine();
        System.out.println(name);
    }
   }
    import java.util.*;
    public class javaprogramming101{
        public static void main(String[] args){
String fullname="jhon cena";
System.out.println(fullname.length());
System.out.println(fullname.toUpperCase());
System.out.println(fullname.toLowerCase());
System.out.println(fullname.trim());
System.out.println(fullname.substring(0,4));
System.out.println(fullname.replace('j','d'));

        }
    }

import java.util.*;
public class javaprogramming101{
    public static void main(String[] args){
        String firstname="naman";
String lastname="singh";
String fullname= firstname + " " + lastname;
System.out.println(fullname);
System.out.println(fullname.length());
    }
}
import java.util.*;
public class javaprogramming101{
    public static void printletters(String str){
        for(int i=0; i<str.length();i++){
            System.out.print(str.charAt(i));
        }
    }
    public static void main(String[] arg
        String firstname = "naman";
        String lastname = "singh";
String fullname= firstname + " " + lastname;
printletters(fullname);
        
    }
}
import java.util.*;
public class javaprogramming101{
    public static void main(String []args){
        System.out.println(5&6);
    }
}
import java.util.*;
public class javaprogramming101{
    public static void main(String[] args){
        System.out.println(
5<<2
        );
    }
}
import java.util.*;
public class javaprogramming101{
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
    }}*/


//divide and conquer

