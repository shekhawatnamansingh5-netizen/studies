import java.util.*;
import java.util.Collections;
public class javaprogramming103 {
    /*public static void mergesort(int arr[],int si,int ei){
if(si>=ei){
    return;

}
int mid=si+(ei-si)/2;
mergesort(arr,si,mid);
mergesort(arr,mid+1,ei);
merge(arr,si,mid,ei);
    }
    public static void merge(int arr[],int si,int mid ,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k++]=arr[i++];
                
            }
            else{
                temp[k++]=arr[j++];
                
            }
            
        }
        while(i<=mid){
            temp[k++]=arr[i++];

        }
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        for(k=0,i=si;k<temp.length;k++,i++){
arr[i]=temp[k];

        }
    }
    public static void printarr(int arr[]){
        int i;
        for(i=0;i<arr.length;i++){
            System.out.print(arr + " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        int arr[]={6,3,9,5,2,8};
mergesort(arr,0,arr.length-1);
printarr(arr);
    }
    }
   // Merge Sort Program
// File Name: javaprogramming103.java

public class javaprogramming103 {

    // Merge Sort function
    public static void mergesort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;

        mergesort(arr, si, mid);
        mergesort(arr, mid + 1, ei);
        merge(arr, si, mid, ei);
    }

    // Merge function
    public static void merge(int arr[], int si, int mid, int ei) {

        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    // Print array
    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String args[]) {
        int arr[] = {6, 3, 9, 5, 2, 8};

        mergesort(arr, 0, arr.length - 1);
        printarr(arr);
    }
}
public class javaprogramming103{
public static void printarr(int arr[]){
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] +" ");}}
public static void quicksort(int arr[],int si,int ei){
    if(si>=ei){
        return;}
    int pidx=partition(arr,si,ei);
    quicksort(arr,si,pidx-1);
quicksort(arr,pidx+1,ei);}
public static int partition(int arr[],int si,int ei){
    int pivot=arr[ei];
    int i=si-1;//jagah banani hai pivot se choti value ke liye
    for(int j=si;j<ei;j++){
        if(arr[j]<=pivot){
            i++;//swap
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;}
    }i++;
    int temp=pivot;
    arr[ei]=arr[i];
    arr[i]=temp;
    return i;}
public static void main(String args[]){
int arr[]={6,3,9,8,2,5};
quicksort(arr,0,arr.length-1);
printarr(arr);
}}
public class javaprogramming103{
    public static int search(int arr[],int tar,int si,int ei){
        if(si>ei){
return -1;

        }
        //kaam
        int mid =si+(ei-si)/2;
        //case found
        if(arr[mid]==tar){
            return mid;
        }
        //L1 pe mid
        if(arr[si]<=arr[mid]){
            //case a: left
            if(arr[si]<=tar && tar<=arr[mid]){
                return search(arr,tar,si,mid);

            }
            else{ //case b:right
                return search(arr,tar,mid+1,ei)
;            }
        }
        // L2 pe mid
        else{
            //case c : right
            if(arr[mid]<tar && tar<=arr[ei]){
                return search(arr,tar,mid+1,ei);
            
            }
            else{ //case d:left
                return search(arr,tar,si,mid-1);
            }
        }
    }
    public static void main(String[] a){
        int arr[]={4,5,6,7,0,1,2,};
        int target=1;
        int tarindex=search(arr,target,0,arr.length-1);
        System.out.println(tarindex);

    }

}
public class javaprogramming103{
public static int power(int a,int n){
    if(n==0){
        return 1;
    }
    return a*power(a,n-1);
}
public static void main(String args[]){

    int ans=power(2,10);
    System.out.println(ans);
}}
//NEW RECURSION TECH BACKTRACKING
public static void printarr(int arr[]){
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");

    }
    System.out.println();
}
public static void changearr(int arr[],int i,int val){
    //base case
    if(i==arr.length){
        printarr(arr);
        return;
    }
    //recursion(kaam)
arr[i]=val;
changearr(arr,i+1,val+1);//fnc call step
arr[i]=arr[i]-2;//backtrackking
    
}
public static void main(String[] args){
    int arr[] =new int[10];
    changearr(arr,0,1);
    printarr(arr);
}
}*
public static void findsubsets(String str,String ans,int i){
    if(i==str.length()){
        if(ans.length()==0){
System.out.println("null");
        }
        else{
            System.out.println(ans);
        }
        return;
        }
    //recursion
    //yes choice
    findsubsets(str,ans+str.charAt(i),i+1);
    //no choice
    findsubsets(str,ans,i+1);

}
public static void main(String[] args){
    String str="abc";
    findsubsets(str ,"",0);
}
    }

public static void findsubsets(String str,String ans,int n){
if(n==str.length()){
    if(ans.length()==0){
        System.out.println("null");
    }
    else{
System.out.println(ans);
    }
    return;
}
findsubsets(str,ans+str.charAt(n),n+1);
findsubsets(str,ans,n+1);
}
public static void main(String[] arfd){
    String str="abcd";
    findsubsets(str, "",0);
}
}
public static void findpermutation( String str,String ans       ){
//base case
if(str.length()==0){
    System.out.println(ans);
    return;
}
for(int i=0;i<str.length();i++){
    char curr=str.charAt(i);
    String newstr=str.substring(0,i)+str.substring(i+1);
    findpermutation(newstr,ans+curr);


}
}
public static void main(String[] hdgi){
    String str="abc"
    ;
    findpermutation(str,"");
}}*
public static void printboard(char board[][]){
    System.out.println("------chess board------");
    for(int i=0;i<board.length;i++){
        for(int j=0;j<board.length;j++){
System.out.print(board[i][j]+ " ");
        }
        System.out.println();
    }
}public static void nqueens(char board[][],int row){
    //base
    if(row==board.length){
        printboard(board);
        return;

    }
    //kaam //coloumn loop
for(int j=0;j<board.length;j++){
    board[row][j]='Q';
    nqueens(board,row+1);
    board[row][j]='X';   }
}
public static void main(String[] args){
    int n=2;
    char board[][]=new char[n][n];
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            board[i][j]='x';
        }
        nqueens(board,0);
    }
}
}*/
/*public static void main(String[] djhcd){
ArrayList<String> list=new ArrayList<>();
ArrayList<Integer> list2=new ArrayList<>();
ArrayList<Boolean> list3=new ArrayList<>();
list2.add(1);
list2.add(2);
list2.add(3);
list2.add(4);
list2.add(5);
//System.out.println(list2);
/*int element=list2.get(4);
System.out.println(element);
//list2.remove(2);
//System.out.println(list2);
list2.set(2,14);
System.out.println(list2);
System.out.println(list2.size());
System.out.println(list2.contains(14));
System.out.println(list2.contains(20));
list2.add(2,10);
System.out.println(list2);
System.out.println(list2.size());
System.out.println(list2.size());
for(int i=0; i<list2.size();i++){
    System.out.print(list2.get(i)+ " ");
    
    
}

}}
public static void main(String[] aidhe){
    ArrayList<Integer> list=new ArrayList<>();
list.add(1);
list.add(2);
list.add(3);
list.add(4);
list.add(5);
//reverse list
for(int i=list.size()-1;i>=0;i--){
    System.out.print(list.get(i)+ " ");
}

}}
public static void main(String args[]){
    ArrayList<Integer> list=new ArrayList<>();
    list.add(2);list.add(5);list.add(9);list.add(6);list.add(8);
    int max=Integer.MIN_VALUE;
    for(int i=0;i<list.size();i++){
        max=Math.max(max, list.get(i));

        }
        System.out.println("max element is "+ max);

    }
}

public static void swap(ArrayList<Integer> list, int idx1,int idx2){
    int temp=list.get(idx1);
    list.set(idx1,list.get(idx2));
    list.set(idx2,temp);
}
public static void main(String[] args){
    ArrayList<Integer> list=new ArrayList<>();

    list.add(2);list.add(5);list.add(9);list.add(6);list.add(8);
    int idx1=1 ,idx2=3;
    System.out.println(list);
    swap(list,idx1,idx2);
    System.out.println(list);
    collection.sort(list);
    System.out.println(list);
    

}
}

public static void main(String[] args){
    ArrayList<Integer> list=new ArrayList<>();

    list.add(2);list.add(5);list.add(9);list.add(6);list.add(8);
    System.out.println(list);
    Collections.sort(list);//asending order
    System.out.println(list);
    //desending order
    Collections.sort(list,Collections.reverseOrder());
    System.out.println(list);
}
}

public static void main(String[] argd){
    ArrayList<ArrayList<Integer>> mainlist=new ArrayList<>();
ArrayList<Integer> list=new ArrayList<>();
list.add(1);list.add(2);
ArrayList<Integer> list2=new ArrayList<>();
list2.add(3);list2.add(4);
mainlist.add(list);
mainlist.add(list2);
for(int i=0;i<mainlist.size();i++){
    ArrayList<Integer> currlist=mainlist.get(i);
    for(int j=0;j<currlist.size();j++){
        System.out.print(currlist.get(j)+ " ");
    }
    System.out.println();
}
System.out.println(mainlist);

}
}
public static void main(String[] ardd){
ArrayList<ArrayList<Integer>> mainlist=new ArrayList<>();

ArrayList<Integer> list=new ArrayList<>();
ArrayList<Integer> list2=new ArrayList<>();
ArrayList<Integer> list3=new ArrayList<>();
for(int i=0;i<=5;i++){
    list.add(i*1);
    list2.add(i*2);
    list3.add(i*3);
}
mainlist.add(list);
mainlist.add(list2);
mainlist.add(list3);
System.out.println(mainlist);
for(int i=0;i<mainlist.size();i++){
ArrayList<Integer> currlist=mainlist.get(i);
for(int j=0;j<currlist.size();j++){
    System.out.println(currlist.get(j)+ " ");
}

}

}
}
public static int storewater(ArrayList<Integer> height){
    int maxwater=0;
    //brute force
    for(int i=0;i<height.size();i++){
        for(int j=i+1;j<height.size();j++){
            int ht=Math.min(height.get(i),height.get(j));
            int width=j-i;
            int currwater=ht*width;
            maxwater=Math.max(maxwater, currwater);

        }

    }
    return maxwater;

}
public static void main(String[] args){
    ArrayList<Integer> height=new ArrayList<>();
    height.add(1);height.add(8);height.add(6);height.add(2);height.add(5);height.add(4);height.add(8);height.add(3);height.add(7);
    System.out.println(tpstorewater(height));

}
public static int tpstorewater(ArrayList<Integer> height){
    int maxwater=0;
    //two pointer approach
    int lp=0;
    int rp=height.size()-1;
    while(lp<rp){
int ht=Math.min(height.get(lp),height.get(rp));
int width=rp-lp;
int currwater=ht*width;
maxwater=Math.max(maxwater,currwater);
if(height.get(lp)<height.get(rp)){
    lp++;
}
else{
    rp--;
}
}
return maxwater;
    }
}
*
public static  boolean printsum1(ArrayList<Integer> list, int target){
    for(int i=0;i<list.size();i++){
        for(int j=i+1;j<list.size();j++){
            if(list.get(i)+list.get(j)==target){
                return true;
            }
            
        }
    }
    return false;
}
public static void main(String[] args){
    ArrayList<Integer>list=new ArrayList<>();
    list.add(1);list.add(2);list.add(3);list.add(4);list.add(5);
    int target=5;
    System.out.println(printsum1(list,target));
}
}
public static boolean tpprintsum1(ArrayList<Integer> list,int target){
    int lp=0;
    int rp=list.size()-1;
    while(lp!=rp){
        if(list.get(lp)+list.get(rp)==target){
            return true;

        }
        if(list.get(lp)+list.get(rp)<target){
            lp++;
        }
        else{
            rp--;

        }
    }
    return false;

}
public static void main(String[] args){
    ArrayList<Integer> list=new ArrayList<>();
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    list.add(5);
    list.add(6);
    int target=30;
    System.out.println(tpprintsum1(list,target));
}}
//rotation and sort
public static boolean pairsum2(ArrayList<Integer> list,int target){
    int bp=-1;//bp=breakingpoint,piviot
    int n=list.size();
    for(int i=0;i<list.size()-1;i++){
        if(list.get(i)>list.get(i+1)){
            bp=i;
            break;
        }

    }
    int lp=bp+1;
    int rp=bp;
    while(lp!=rp){
        //case1
        if(list.get(lp)+list.get(rp)==target){return true;}
        //case2
        if(list.get(lp)+list.get(rp)>target){
lp=(lp+1)%n;}
        else{rp=(n+rp-1)%n;} }
        return false;
    }
    public static void main(String[] argd){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11); list.add(15); list.add(6); list.add(8); list.add(9);list.add(10);
        int target=16;
        System.out.print(pairsum2(list,target));
    }
}*/
public static boolean pairsum2(ArrayList<Integer> list,int target){
    int bp=-1;//bp=breakingpoint,piviot
    int n=list.size();
    for(int i=0;i<list.size()-1;i++){
        if(list.get(i)>list.get(i+1)){
            bp=i;
            break;
        }

    }
    int lp=bp+1;
    int rp=bp;
}}
