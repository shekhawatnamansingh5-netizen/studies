import java.util.*;
public class hashing {
   /*  public static void main(String[] args){
        HashMap<String,Integer> hm=new HashMap<>();
        //insert-0(1)
        hm.put("India",100);
        hm.put("US",50);
        hm.put("China",150);
        System.out.println(hm);
//get-o(1)
int population=hm.get("India");
        
System.out.println(population);
System.out.println(hm.get("indonesia"));
     //contains key-o(1)
     System.out.println(hm.containsKey("India"));
     System.out.println(hm.containsKey("Indonesia"));  

      //remove-o(1)
      System.out.println(hm.remove("India"));
      System.out.println(hm);
//size-o(1)
System.out.println(hm.size()+" ");
//isEMPYY
System.out.println(hm.isEmpty());
hm.clear();
System.out.println(hm.isEmpty());    }
}
//
public static void main(String[] args){
    HashMap<String,Integer>hm=new HashMap<>();
    hm.put("India",100);
    hm.put("US",50);
    hm.put("China",150);
    hm.put("Indonesia",6);
    hm.put("nepal",5);
    Set<String> keys=hm.keySet();
    for(String k:keys){
        System.out.println("keys="+k+",value="+hm.get(k));
    }
}
}*/
class HashMap<k,V>{
    private class Node{
        k key;
        V value;
        public Node(k key, V value){
            this.key=key;
            this.value=value;
        }
    }
    private int n;
    private int N;//size
    private LinkedList<Node>buckets[];
    @SuppressWarnings("unchecked")
    public HashMap(){
        this.N=4;
        this.buckets=new LinkedList[4];
        for(int i=0;i<4;i++){
this.buckets[i]=new LinkedList<>();

        }}
        public void put(k key,V value){
            int bi=hashfunction(key);
            int di=searchinLL(key);//valid or -1
            if(di!=-1){
Node node=buckets[bi].get(di);
node.value=value;
            }
            else{
                buckets[bi].add(new Node(key,value));
                        N++;
            }
            double lambda=n/N;
            if(lambda>2.0){
                rehash();
            }

        }
        private int hashfunction(k key){
            int hc=key.hashCode();
            return Math.abs(hc)%N;

        }
        private int searchinLL(k key,int bi){
            LinkedList<Node>ll=buckets[bi];
            int di =0;
            for(int i=0;i<ll.size();i++){
                Node node=ll.get(i);
                if(node.key==key){
                    return di;

                }
                di++;
            }
            return -1;
        }
        @SuppressWarnings("unchecked")
        private void rehash(){
            LinkedList<Node> oldbuck[]=buckets;
            buckets=new LinkedList[N*2];
            N=2*N;
            for(int i=0;i<buckets.length();i++){

            }
        }

        }



}

