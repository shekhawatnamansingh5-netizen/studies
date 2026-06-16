import java.util.*;
public class BST {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }}//build a bst
        public static Node insert(Node root, int val){
            if(root==null){
                root=new Node(val);
                return root;

            }
            if(root.data>val){
                root.left=insert(root.left,val);

            }
            else{
                root.right=insert(root.right,val);
            }
            return root;
        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
            }
            public static boolean search(Node root, int key){
                if(root==null){
                    return false;}

                
                if(root.data==key){
                    return true;
                }
                if(root.data>key){
                    return search(root.left,key);
                }
                else{
                    return search(root.right,key);
                }
                }
        public static Node delete(Node root,int val){
            if(root.data>val){
                root.left=delete(root.left,val);

            }
            else if(root.data<val){
                root.right=delete(root.right,val);
            }
            else{
                //case 1 leaf node
                if(root.right==null && root.left==null){
                    return null;
                }
                //case 2 one child
                if(root.right==null){
                    return root.left;
                }
                else if(root.left==null){
                    return root.right;
                }
                //case 3 two child
                Node IS = findinordersuccsesor(root.right);
                root.data=IS.data;
                root.right=delete(root.right,IS.data);
            }
            return root;

            }
            public static Node findinordersuccsesor(Node root){
                while(root.left!=null){
                    root=root.left;
                    
                }
                return root;
            }
            public static void printinrange(Node root, int k1, int k2) {
                if (root == null) {
                    return;
                }
            
                // Case 1: Current node is within the range
                if (root.data >= k1 && root.data <= k2) {
                    // Go left first to keep the printed output in sorted (inorder) order
                    printinrange(root.left, k1, k2);
                    System.out.print(root.data + " ");
                    printinrange(root.right, k1, k2);
                } 
                // Case 2: Current node is too small, valid values can only be on the right
                else if (root.data < k1) {
                    printinrange(root.right, k1, k2);
                } 
                // Case 3: Current node is too big, valid values can only be on the left
                else {
                    printinrange(root.left, k1, k2);
                }
            }
            public static void printpath(ArrayList<Integer> path){
                for(int i=0; i<path.size();i++){
                    System.out.print(path.get(i) + "->");
                }
                System.out.println("null");
            }
            public static void printroot2leaf(Node root, ArrayList<Integer> path){
         if(root==null){
            return;
         }
         path.add(root.data);
         if(root.left==null && root.right==null){
            printpath(path);
         }
          
           printroot2leaf(root.left,path);
              printroot2leaf(root.right,path);
              path.remove(path.size()-1);

            }
        public static boolean isvalidbst(Node root, Node min, Node max){
            if(root==null){
                return true;
            }
            if(min!=null && root.data<=min.data){
                return false;
            }
            if(max!=null && root.data>=max.data){
                return false;
            }
            return isvalidbst(root.left,min,root) && isvalidbst(root.right,root,max);

            }
        
            
    public static void main(String[] args) {
        int values[]={8,5,3,6,10,11};
        Node root=null;
         for(int i=0; i<values.length; i++){
            root=insert(root,values[i]);
        }
        inorder(root);
        System.out.println();
    
   /*  if(search(root,1)){
        System.out.println("found");

    }
    else{
        System.out.println("not found");
    }*/
  // delete(root,10);
  // inorder(root);
   
   //System.out.println("Nodes in range [" + k1 + ", " + k2 + "]:");
  // printinrange(root,5,12);
//   printroot2leaf(root,new ArrayList<>());
if(isvalidbst(root,null,null)){
    System.out.println("valid bst");
}
else{
    System.out.println("not valid bst");
}
}
}


