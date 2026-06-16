import java.util.*;
public class linkedlist {
    public static class Node{
   int data;
   Node next;
   public Node(int data){
    this.data=data;
    this.next=null;

   }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public void addfirst(int data){
    //step1 cnn
    Node newNode= new Node(data);
    size++;
    if(head==null){
        head=tail=newNode;
        return;
    }
    //step2 nnn=h
    newNode.next=head;
    //step3 h=nn
    head=newNode;
    }
    public static void addlast(int data){
        Node newNode= new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;

    }
    public static void print(){
        if(head==null){
            System.out.print("LL is empty");
return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;

        }
        System.out.print("null ");
    }
public static void add(int idx,int data){
    Node newNode= new  Node(data);
   /*if(idx==0){
        addfirst(data);
        return;}*/
        size++;
    
    Node temp=head;
    int i=0; 
    while (i<idx-1){
        temp=temp.next;
        i++;

    }
    newNode.next=temp.next;
    temp.next=newNode;
    
}
public static int removefirst(){
    if(size==0){
        System.out.println("LL is enpty");
        return Integer.MAX_VALUE;}
        else if(size==1){
            int val =head.data;
            head=tail=null;
            size=0;
        }
    
    int val=head.data;
    head=head.next;
    size--;
    return val;
}
public static int removelast(){
    if(size==0){
        System.out.print("LL is empty");
        return Integer.MIN_VALUE;

    }
    else if(size==1){
        int val=head.data;
        head=tail=null;
        size=0;
        return val;



    }
    //prev=i= size-2
    Node prev=head;
    for(int i=0;i<size-2;i++){
        prev=prev.next;


    }
    int val=prev.next.data;//tail.data
    prev.next=null;
    size--;
    tail=prev;
    return val;

    
}
public static int itrsearch(int key){
    Node temp=head;
    int i=0;
    while(temp!=null){
        if(temp.data==key){
            return i;}
temp=temp.next;
i++;
        }
        return -1;
    }
    public static int helper(Node head,int key){
        if(head==null){
            return -1;

        }
        if(head.data==key){
            return 0;

        }
        int idx=helper(head.next,key);
            if(idx==-1){
                return -1;
            }
            return idx+1;

        }
        public static int recsearch(int key){
            return helper(head,key);
        }


        public static void reverse(){
            Node prev =null;
            Node curr=tail=head;
            Node next;
            while (curr!=null){
                next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
            }
            head=prev;
        }


        public static void deletenthfromend(int n){ 
//claculate size of ll
int sz=0;
Node temp=head;
while(temp!=null){
    temp=temp.next;
    sz++;

}
        
        if(n==sz){
            head=head.next;//remove first
            return;

        }
        //size-n
        int i=1;
        int itofind =sz-n;
        Node prev=head;
        while(i<itofind){
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
    
    }

    public static Node findmid(Node head){
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

        }
        return slow;
    }
    public static boolean checkpalindrome(){
        if(head==null || head.next==null){
            return true;

        }
        //step1 find mid
        Node midnode= findmid(head);
        //step2 reverse 2nd half
        Node prev=null;
        Node curr=midnode;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;

        }
        Node right=prev;
        Node left=head;
        //step3 check left half and right half
        while(right!=null){
            if(left.data!=right.data){
                return false;
            }
            left=left.next;
            right=right.next;


        }
        return true;

    }
    public static boolean iscycle(){
Node slow=head;
Node fast=head;
while(fast!=null && fast.next!=null){
    slow=slow.next;
    fast=fast.next.next;
    if(slow==fast){
        return true;
    }

    }
return false;
    }
    public static void removecycle(){
        //detect cycle
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }}
            if(cycle==false){
                return;
            }
            //find meeting point
            slow=head;
            Node prev=null; //last node
            while(slow!=fast){
                prev=fast;
                slow=slow.next;
                fast=fast.next;
            }
            //remove cycle  last.next=null;
            prev.next=null;
            

        }

        private Node getmid (Node head){
            Node slow=head;
            Node fast=head.next;
            while(fast!=null&&fast.next==null){
                slow=slow.next;
                fast=fast.next.next;

            }
            return slow;
        }

        public Node mergesort(Node head){
            if(head==null||head.next==null){
                return head;

            }
        Node mid=getmid(head);
        Node righthead=mid.next;
        mid.next=null;
        Node newleft=mergesort(head);
        Node newright=mergesort(righthead);
        return merge(newleft,newright);
    }
        
        public Node merge(Node head1,Node head2){
            Node mergedLL=new Node(-1);
            Node temp=mergedLL;
            while(head1!=null && head2!=null){
                if(head1.data<=head2.data){
                    temp.next=head1;
                    head1=head1.next;
                    temp=temp.next;
                }
                else{
                    temp.next=head2;
                    head2=head2.next;
                    temp=temp.next;

                }


                }
                while(head1!=null){
                    temp.next=head1;
                    head1=head1.next;
                    temp=temp.next;

                }
                while(head2!=null){
                    temp.next=head1;
                    head1=head2.next;
                    temp=temp.next;
            }
            return mergedLL.next;
        }
        

        

    public static void main(String[] args) {
 LinkedList ll=new LinkedList();
 ll.addFirst(1);
 ll.addFirst(2);
    ll.addFirst(3);
    ll.addFirst(4);
            ll.addFirst(5);
            ll.print();
            

    }
} 
public class frameworkll{
    public static class node{
        
    }
}
     /*   // linkedlist ll=new linkedlist();
    
//ll.addlast(1);
//ll.addlast(2);
//ll.addlast(1);
        
        
      //  ll.print();
        //System.out.println(ll.recsearch(3));
        //System.out.println(ll.recsearch(10));
       // ll.reverse();
       //ll.deletenthfromend(3);
         //   System.out.println();
        // System.out.println();
        // System.out.println(checkpalindrome());

        head=new Node(1);
        Node temp=new Node(2);
        head.next=temp;
//head.next=new Node(2);
head.next.next=new Node(3);
     head.next.next.next=temp;

        System.out.println(iscycle());
        removecycle();
        System.out.println(iscycle());
    }
} */


    
