import java.util.*;
public class heaps{
static class heap{
    ArrayList<Integer> arr=new ArrayList<>();
    public void add(int data){
//add lastindx
arr.add(data);
int x=arr.size()-1;
int par=(x-1)/2;
while(arr.get(x)<arr.get(par)){
    //swap
    int temp=arr.get(x);
    arr.set(x,arr.get(par));
    arr.set(par,temp);
    x=par;
    par=(x-1)/2;
}
    }
    public int peek(){
return arr.get(0);
    }
    public int remove(){
        int data=arr.get(0);
        //step1=swap and last and first
        int temp=arr.get(0);
        arr.set(0,arr.get(arr.size()-1));
        arr.set(arr.size()-1,temp);
       // step 2 delete
       arr.remove(arr.size()-1);
       //step 3
       heapify(0);
       return data;
    }
public void heapify(int i){
    int left=2*i+1;
    int right=2*i+2;
    int minidx=i;
    if(left<arr.size() && arr.get(minidx)>arr.get(left)){
        minidx=left;
    }
    if(right<arr.size() && arr.get(minidx)>arr.get(right)){
minidx=right;
}
if(minidx!=i){
    //swap
    int temp=arr.get(i);
    arr.set(i,arr.get(minidx));
    arr.set(minidx,temp);
}
}
public boolean isEMPTY(){
    return arr.size()==0;
}

}
public static void main(String[] args){
    heap pq=new heap();
    pq.add(3);
    pq.add(4);
    pq.add(1);
    pq.add(5);
    while(!pq.isEMPTY()){//heap sort
        System.out.println(pq.peek());
        pq.remove();
    }
}
}