import java.util.*;
public class staccks /* 
{
    static class stack{
        static ArrayList<Integer> list=new ArrayList<>();

        public static boolean isEmpty(){
            return list.size()==0;
        }
        //push
        public static void push(int data){
list.add(data);
        }
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top =list.get(list.size()-1);
list.remove(list.size()-1);
return top;
        }
        //peek
        public static int peek(){
            if(isEmpty()){
                return-1;
            }
            return list.get(list.size()-1);

        }
    } //arraylist end
   {
    static class Node{
int data;
Node next;
Node (int data){
    this.data=data;
    this.next=null;
}
    }
    static class stack{
        static Node head=null;
        public static boolean isEmpty(){
return head ==null;
        }
        //push
        public static void push(int data){
            Node newNode=new Node(data);
            if(isempty()){
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
         }
         //pop
         public static int pop(){
            if(isEmpty()){
                return -1;

            }
            int top =head.data;
            head=head.next;
            return top;

         }
         //peek 
         public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
         }
            
        }//linked list end 
    
   {
    public static void main(String[] args){
Stack<Integer> s=new Stack<>();
        
        s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();

        }
    }
}
{*//*{
    public static void pushAtBottom(Stack<Integer> s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;

        }
        int top=s.pop();
        pushAtBottom(s,data);
s.push(top);}*/
    /* 
    public static void main(String[] args){
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        pushAtBottom(s,4);
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}//bookmark 2
{
    public static String reverseString(String str){
int idx=0;
Stack<Character> s=new Stack<>();
  while(idx<str.length()){
    s.push(str.charAt(idx));
    idx++;}
    StringBuilder result=new StringBuilder(" ");
    while(!s.isEmpty()){
        char curr=s.pop();

        result.append(curr);
    }
    
    return result.toString();
    

  
 
    }
  
  public static void main(String []args){
    String str="hello";
    String result=reverseString(str);
    System.out.println(result);
  }

}
public static void main(String[] args){
    Stack<Integer> s=new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
    reverseStack(s);
    printStack(s);
    

}
public static void printStack(Stack<Integer> s){
    while(!s.isEmpty()){
System.out.println(s.pop());
    }
}
public static void reverseStack(Stack<Integer> s){
    if(s.isEmpty()){
        return;}
        int top=s.pop();
        reverseStack(s);
        pushAtBottom(s,top);

    }
}
{end
{
    public static void main(String[] argd){
     int stocks[]={100,80,60,70,60,85,100};
     int span[]=new int[stocks.length];
     stocksSpan(stocks,span);
     for(int i=0;i<span.length;i++){
System.out.println(span[i]+ " ");
     }
     
    }
    public static void stocksSpan(int stocks[],int span[]){
Stack<Integer> s=new Stack<>();
span[0]=1;//always true condition;
s.push(0);
for(int i=1;i<stocks.length;i++){
    int currprice=stocks[i];
    while(!s.isEmpty() && currprice>stocks[s.peek()]){
        s.pop();

    }
    if(s.isEmpty()){
        span[i]=i+1;

    }
    else{
int prevhigh=s.peek();
span[i]=i-prevhigh ;       
    }
    s.push(i);
}

    }
}

{
    public static void main(String[] args){
        int arr[]={6,8,0,1,3};
        Stack<Integer> s=new Stack<>();
        int nxtGreater[]=new int [arr.length];
        for(int i=arr.length-1;i>=0;i--){
            //while
            while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
                s.pop();

            }
            //if else
                if(s.isEmpty()){
                    nxtGreater[i]=-1;
                }
                else{
                    nxtGreater[i]=arr[s.peek()];
                }
                //push in stack
                s.push(i);


        }
        for(int i=0;i<nxtGreater.length;i++){
            System.out.println(nxtGreater[i]+ "");

        }
        System.out.println();

    }
}
{
    public static  boolean isValid(String str){
Stack<Character> s=new Stack<>();
for(int i=0;i<str.length();i++){
    char ch=str.charAt(i);
    //opening
    if(ch=='('||ch=='{'||ch=='['){
        s.push(ch);
    

    }
    else{
        //closing
        if(s.isEmpty()){
            return false;

        }
        if((s.peek()=='(' && ch==')' )||(s.peek()=='{' && ch=='}') ||(s.peek()=='[' && ch==']') ){
            s.pop();}
            else{
                return false;
            }
        }
    }
    if(s.isEmpty()){
        return true;
    }
    else{
        return false;

    }
    }
    public static void main(String[] ats){
String str="((a+b))";
System.out.print(isDuplicate(str));
    }

    public static boolean isDuplicate(String str){
        Stack<Character> s=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            //closing
            if(ch==')'){
                int count=0;
                while(s.pop()!=')'){
                    count++;

                }
                if(count<1){
                    return true;
                    
                }}
                else{
                    //opening
                    s.push(ch);
                }
            }
            return false;
        }
    }

{// most impoertant question
    public static void MaxArea(int arr[]){
        int maxarea=0;
        int nsl[]=new int[arr.length];
        int nsr[]=new int [arr.length];
        //nsr
        Stack<Integer> s=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty() && arr[s.peek()] >=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            }
            else{
                nsr[i]=s.peek();}
                s.push(i);

            }
            //nsl
            s=new Stack<>();//reinitialise stack
            for(int i=0;i<arr.length;i++){
                while(!s.isEmpty() && arr[s.peek()] >=arr[i]){
                    s.pop();

                }
                if(s.isEmpty()){
                    nsl[i]=-1;
                }
                else{
                    nsl[i]=s.peek();
                }
                s.push(i);
            }
        //currarea
        for(int i=0;i<arr.length;i++){
            int height=arr[i];
            int width=nsr[i]-nsl[i]-1;
            int currarea=height*width;
            maxarea=Math.max(currarea,maxarea);}
            System.out.println("the maximum area in histogram is"+maxarea);
        }
            public static void main(String[] args){
                int arr[]={2,1,5,6,2,3};
                MaxArea(arr);
            

            }

        }*/
       //traprain water

        // Function with O(n) time and O(1) space
      { public static int trapRainWater(int[] height) {
            int left = 0, right = height.length - 1;
            int leftMax = 0, rightMax = 0;
            int water = 0;
    
            while (left <= right) {
                if (height[left] < height[right]) {
                    if (height[left] >= leftMax) {
                        leftMax = height[left];
                    } else {
                        water += leftMax - height[left];
                    }
                    left++;
                } else {
                    if (height[right] >= rightMax) {
                        rightMax = height[right];
                    } else {
                        water += rightMax - height[right];
                    }
                    right--;
                }
            }
    
            return water;
        }
    
        // Main function
        public static void main(String[] args) {
            int[] height = {7, 0, 4, 2, 5, 0, 6, 4, 0, 5};
    
            int result = trapRainWater(height);
    
            System.out.println("Total trapped water = " + result);
        }
    }