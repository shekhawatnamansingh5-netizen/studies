public class tries {
   /*  static class Node{
        Node children[]=new Node[26];
        boolean eow=false;
        Node(){
            for(int i=0;i<26;i++){
                children[i]=null;

            }
        }
    }
    public static Node root=new Node();
    public static void inserttrie(String word){
        Node curr=root;
        for(int level=0;level<word.length();level++){
            int idx=word.charAt(level)-'a';
            if(curr.children[idx]==null){
                curr.children[idx]=new Node();

            }
            curr=curr.children[idx];
        }

    
    curr.eow = true;
    }
public static boolean search(String key){
    Node curr=root;
    for(int level=0;level<key.length();level++){
    int idx =key.charAt(level)-'a';
    if(curr.children[idx]==null){
        return false;
    }
    curr=curr.children[idx];
    }
    return curr.eow=true;

}
public static boolean wordbreak(String key) {
    if (key.length() == 0) {
        return true;
    }

    for (int i = 1; i <= key.length(); i++) {
        if (search(key.substring(0, i)) &&
            wordbreak(key.substring(i))) {
            return true;
        }
    }

    return false;
}
    public static void main(String[] args){
        //String words []={"the","a","there","their","any","thee"};
        String arr[]={"i","like","sam","samsung","samsung","ice"};
        for(int i=0;i<arr.length;i++){
            inserttrie(arr[i]);
        }
        String key="ilikesamsung";
            System.out.println(wordbreak(key));
        /*System.out.println(search("thee"));
        System.out.println(search("thor"));
        System.out.println(search("any"));
System.out.println(search("anoying"));}}*/
static class Node {
    Node children[]=new Node[26];
    boolean eow=false;
    int freq;
    public Node(){
for(int i=0;i<26;i++){
    children[i]=null;
}
freq=1;
}}
public static Node root=new Node();
public static void insert(String word){
    Node curr=root;
    for(int level=0; level<word.length();level++){
        int idx=word.charAt(level)-'a';
        if(curr.children[idx]==null){
            curr.children[idx]=new Node();
        }
        else{
            curr.children[idx].freq++;
        }curr=curr.children[idx];
    }
}
public static void findprefix(Node root, String ans){
if(root==null){return;}
if(root.freq==1){System.out.println(ans);return;}
for(int i=0;i<root.children.length;i++){
    if(root.children[i]!=null){
        findprefix(root.children[i],ans+(char)(i+'a'));
    }

}
}
public static String ans="";
public static void largestword(Node root, StringBuilder temp){
    if(root==null){
        return;
    }
    for(int i=0; i<26;i++){
        if(root.children[i]!=null && root.children[i].eow==true){
    char ch=(char)(i+'a');
    temp.append(ch);
    if(temp.length()>ans.length()){
        ans=temp.toString();
    }
    largestword(root.children[i],temp);
    temp.deleteCharAt(temp.length()-1);
        }
    }
}
public static boolean Statrswith(String prefix){
    Node curr=root;
    for(int i =0;i<prefix.length();i++){
        int idx=prefix.charAt(i)-'a';
        if(curr.children[idx]==null){
            return false;
        } curr=curr.children[idx];
    } return true;
}
public static int Countnodes(Node root){
    if(root==null){
        return 0;
    }
    int count=0;
    for(int i=0;i<root.children.length;i++){
        if(root.children[i]!=null){
            count+=Countnodes(root.children[i]);

        }
    }
    return count+1;
}
public static void main(String args[]){
    /*String arr[]={"zebra","dog","duck","dove"};
    for(int i=0;i<arr.length;i++){
        insert(arr[i]);
    }  
    root.freq=-1;
    findprefix(root," "); 
    String words[]={"apple","app","mango","man","woman"};
    String prefix1="app";
    String prefix2="moon";
    for(int i=0;i<words.length;i++){
        insert(words[i]);

    }
    System.out.println(Statrswith(prefix1));
    System.out.println(Statrswith(prefix2));
    String str="ababa";
    for(int i=0;i<str.length();i++){
        String suffix=str.substring(i);
        insert(suffix);


    }
    System.out.println(Countnodes(root));*/
    String words[]={"a","banana","app","ap","apply","apple"};
    for(int i=0;i<words.length;i++){
    insert(words[i]);
    }
    largestword(root,new StringBuilder(""));
    System.out.println(ans);
}
}
         

