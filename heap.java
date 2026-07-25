import java.util.*;
public class heap {
    /*public static void main(String[] argd){
        PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(3);
        pq.add(4);
        pq.add(2);
        pq.add(1);
        while(!pq.isEmpty()){
            System.out.println(pq.peek());
            pq.remove();


        }
    }
}

static class student implements Comparable<student>{
    String name;
    int rank;
    public student(String name, int rank){
        this.name=name;
        this.rank=rank;

    }
    @Override
    public int compareTo(student s2){
        return this.rank-s2.rank;
    }
}
public static void main(String[] args){
    PriorityQueue<student> pq=new PriorityQueue<>();
    pq.add(new student("Alice",3));
    pq.add(new student("Bob",1));
    pq.add(new student("Charlie",2));
    while(!pq.isEmpty()){
        System.out.println(pq.peek().name+" "+pq.peek().rank);
        pq.remove();
    }
}
static class heaps{
ArrayList<Integer> arr=new ArrayList<>();
public void add(int data){
    arr.add(data);
    int x=arr.size()-1;
    int par =(x-1)/2;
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
    //step1=swap and last and first
    int data=arr.get(0);
    int temp=arr.get(0);
    arr.set(0,arr.get(arr.size()-1));
    arr.set(arr.size()-1,temp);
        //step 2 delete last
    arr.remove(arr.size()-1);
    //step 3 heapify
    heapify(0);
    return data;
}
private void heapify(int i){
    int leftC=2*i+1;
    int rightC=2*i+2;
    int minIdx=i;
    if(leftC<arr.size() && arr.get(minIdx)>arr.get(leftC)){
        minIdx=leftC;

    }
    if(rightC<arr.size() && arr.get(minIdx)>arr.get(rightC)){
        minIdx=rightC;
    }
    if(minIdx!=i){
        //swap;
        int temp=arr.get(i);
        arr.set(i,arr.get(minIdx));
        arr.set(minIdx,temp);
        heapify(minIdx);
    }
}
public boolean isEmpty(){
    return arr.size()==0;
}


}
public static void main(String[] args){
    heaps pq=new heaps();
    pq.add(3);
    pq.add(4);
    pq.add(1);
    pq.add(5);
    while(!pq.isEmpty()){
        System.out.println(pq.peek());
        pq.remove();
    }

}}*///sliding window maximum
static class pair implements Comparable <pair>{
    int val;
    int idx;
    public pair(int val, int idx){
        this.val=val;
        this.idx=idx;}
@Override
public int compareTo(pair p2){
    //ascending
    //return this.val-p2.val;
    //descending
    return p2.val-this.val;

}
    

}
public static void main(String[] ARGS){
    int arr[]={1,3,-1,-3,5,3,6,7};
    int k=3;//window size
    int res[]=new int[arr.length-k+1];//(n-k+1)
    PriorityQueue<pair> pq=new PriorityQueue<>();
    //1st window
    for(int i=0;i<k;i++){
        pq.add(new pair(arr[i],i));

    }
    res[0]=pq.peek().val;
    for(int i=k;i<arr.length;i++){
        while(pq.size()>0 && pq.peek().idx<=(i-k)){
            pq.remove();
        }
        pq.add(new pair (arr[i],i));
        res[i-k+1]=pq.peek().val;
    }
    for(int i=0;i<res.length;i++){
        System.out.print(res[i]+" ");
        }
        System.out.println();



}


}
