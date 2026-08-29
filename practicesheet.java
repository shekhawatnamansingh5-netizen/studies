import java.util.*;
public class practicesheet {
  /*   static class Node{
        int data;
        Node next;
        public Node(int data){
this.data=data;
this.next=null;
 }
        }
        public static Node head;
        public static Node tail;
public static void insert(int data){
    Node newnode=new Node(data);
    if(head==null){
        head=tail=newnode;
        return;
    }
    
    tail.next=newnode;
    tail=newnode;
}
public static void print(){
    if(head==null){
        System.out.print("ll is empty");
    }
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"->");
        temp=temp.next;

    }
    System.out.print("NULL");
}
public static void add(int idx,int data){
    Node newnode=new Node(data);
    Node temp=head;
    int i=0;
    while(i<idx-1){
temp=temp.next;
i++;
    }
    newnode.next=temp.next;
    temp.next=newnode;
}
public static void main(String[] args){
    practicesheet ll=new practicesheet();
    ll.insert(1);
    ll.insert(2);
    ll.insert(3);
    ll.add(2,4);
    ll.print();
}
}
public static void main(String[] args){
ArrayList<Integer>arr=new ArrayList<>();
arr.add(1);
arr.add(2);
arr.add(3);
arr.remove(2);

System.out.print(arr.size());
System.out.println();
for(int i=0;i<arr.size();i++){
System.out.print(arr.get(i)+" ");
}
}
public static void main(String[] args){
    ArrayList<Integer>arr=new ArrayList<>();
    arr.add(1);
arr.add(2);
arr.add(5);
arr.add(9);
arr.add(6);
arr.add(8);
int max=Integer.MIN_VALUE;
for(int i=0;i<arr.size();i++){
    max=Math.max(max,arr.get(i));
    }


System.out.print("max element="+max);
}
}
public static void swap(ArrayList<Integer> arr,int idx1,int idx2){
int temp=arr.get(idx1);
arr.set(idx1,arr.get(idx2));
arr.set(arr.get(idx2),temp);
}
}

*/
static class Edge{
    int src;
    int dest;
    int wt;
    public Edge(int s,int d,int w){
        this.src=s;
        this.dest=d;
        this.wt=w;

    }
   
}
public static void creategraph(ArrayList<Edge>[]graph){
    for(int i=0;i<graph.length;i++){
        graph[i]=new ArrayList<>();
    }
    //0-vertex
graph[0].add(new Edge(0,1,5));
//1-vertex
graph[1].add(new Edge(1,0,5));
graph[1].add(new Edge(1,2,1));
graph[1].add(new Edge(1,3,3));
//2-vertex
graph[2].add(new Edge(2,1,1));
graph[2].add(new Edge(2,3,1));
graph[2].add(new Edge(2,4,2));
//3-vertex
graph[3].add(new Edge(3,1,3));
graph[3].add(new Edge(3,2,1));
//4-vertex
graph[4].add(new Edge(4,2,2));
//2's neighbours
for(int i=0;i<graph[2].size();i++){
    Edge e=graph[2].get(i);
    System.out.print(e.dest+" ");
}
}
public static void main(String[]args){
int V=5;
ArrayList<Edge>graph[]=new ArrayList[V];
creategraph(graph);




}    
}



