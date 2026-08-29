import java .util.*;
public class hashing2 {/* 
public static void main(String[] args){
    int arr[]={1,3,2,5,1,3,1,5,1};
    HashMap<Integer,Integer>hm=new HashMap<>();

    for(int i=0; i<arr.length;i++){
    hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
    }
  //  Set<Integer> keySet=hm.keySet();
for(Integer k : hm.keySet()){
    if(hm.get(k)>arr.length/3){
        System.out.println(k);
    }
}
}
public static boolean isanagram(String s, String t){
    if(s.length()!=t.length()){
        return false;
    }
    HashMap<Character,Integer>map=new HashMap<>();
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
    }
    for(int i=0;i<t.length();i++){
        char ch=t.charAt(i);
        if(map.get(ch)!=null){
            if(map.get(ch)==1){
                map.remove(ch);
            }
            else{
                map.put(ch,map.get(ch)-1);
            }
        }
        else{
            return false;
        }
      

    }
    return map.isEmpty();

    }
    public static void main(String[] args){
        String s="race";
        String t="care";
        System.out.println(isanagram(s,t));
}}
*
public static void main(String[] args){
HashSet<String>cities=new HashSet<>();
cities.add("delhi");
cities.add("mumbai");
cities.add("kolkata");
cities.add("chennai");
cities.add("benguluru");
//Iterator it= cities.iterator();
//while(it.hasNext()){
  //  System.out.println(it.next());
//for(String city :cities){
  //  System.out.println(city);
  System.out.println(cities+"unordered");
  LinkedHashSet<String>lhs=new LinkedHashSet<>();
 lhs.add("delhi");
lhs.add("mumbai");
lhs.add("kolkata");
lhs.add("chennai");
lhs.add("benguluru");
System.out.print(lhs+"ordered");
System.out.println();
TreeSet<String> ts=new TreeSet<>();
ts.add("mumbai");
ts.add("kolkata");
ts.add("chennai");
ts.add("benguluru");
System.out.print(ts+"sorted ordered");
}
}
public static void main(String[] args){
int num[]={4,3,2,5,6,7,3,4,2,1};
HashSet<Integer> hs=new HashSet<>();
for(int i=0;i<num.length;i++){
    hs.add(num[i]);

}
System.out.println(hs.size());

}
}
public static void main(String[] args){
int arr1[]={7,3,9};
int arr2[]={6,3,9,2,9,4};
HashSet<Integer> hs=new HashSet<>();
for(int i=0;i<arr1.length;i++){
    hs.add(arr1[i]);

}
for(int i=0;i<arr2.length;i++){
    hs.add(arr2[i]);
}
System.out.println("union of arr1 and arr2="+hs.size());
int count=0;
//intersection
hs.clear();
for(int i=0;i<arr1.length;i++){
    hs.add(arr1[i]);
}
for(int i=0; i <arr2.length;i++){
    if(hs.contains(arr2[i])){//if arr2[i] is present in arr1
        count++;
hs.remove(arr2[i]);//done to remove duplicates from arr2
    }
}
System.out.println("intersection of arr1 and arr2="+count);
}

}
public static String getstart(HashMap<String,String>tickets){
HashMap<String,String>revmap=new HashMap<>();
for(String key:tickets.keySet()){
    revmap.put(tickets.get(key),key);

}
for(String key: tickets.keySet()){
    if(!revmap.containsKey(key)){
        return key;

    }


}
return null;
}
public static void main(String[] args){
    HashMap<String,String>tickets=new HashMap<>();
    tickets.put("chennai","banglore");
    tickets.put("mumbai","delhi");
    tickets.put("goa","chennai");
    tickets.put("delhi","goa");
    String start=getstart(tickets);
    System.out.println(start);
    for(String key:tickets.keySet()){
        System.out.print(start+"->"+tickets.get(start));
        start=tickets.get(start);
    }

}
}*
public static void main(String[] ars){
int arr[]={15,-2,2,-8,1,7,10,23};
HashMap<Integer,Integer>map=new HashMap<>();
int sum=0;
int len=0;
for(int j=0;j<arr.length;j++){
    sum+=arr[j];
    if(map.containsKey(sum)){
        len=Math.max(len,j-map.get(sum));

    }
    else{
        map.put(sum,j);

    }

}
System.out.println("largest subarray with sum =0 =>"+
len);
}}*/
public static void main(String[] aid){
    int arr[]={10,2,-2,-20,10};
    int k=-10;
    HashMap<Integer,Integer>map=new HashMap<>();
    map.put(0,1);
    int sum=0;
    int count=0;
    for(int j=0; j<arr.length;j++){
        sum +=arr[j];
        if(map.containsKey(sum-k)){
            count+=map.get(sum-k);

        }
        map.put(sum,map.getOrDefault(sum,0)+1);

    }System.out.println(count);
} 
}