import java.util.*;


public class binarytree {
    static class Node{
        int data; Node left; Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
    }
    static class Binarytree{
        static int idx=-1;
        public static Node buildtree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;}
                Node newNode=new Node(nodes[idx]);
                newNode.left=buildtree(nodes);
                newNode.right=buildtree(nodes);
                return newNode;

            }
            public static void preorder(Node root){
                if(root==null){
                    
                    System.out.print(-1+" ,");
                    return;
                }
                System.out.print(root.data+" ,");
                preorder(root.left);
                preorder(root.right);

            }
            public static void inOrder(Node root){
                if(root==null){
                    return;
                }
                inOrder(root.left);
                System.out.print(root.data+" ,");
                inOrder(root.right);
            }
            public static void postOrder(Node root){
                if(root==null){
                    return;
                }
                postOrder(root.left);
                postOrder(root.right);
                System.out.print(root.data+" ,");
            }
            public static void LevelOrder(Node root){
                if(root==null){
                    return;
                }
                Queue<Node>q=new LinkedList<>();
                q.add(root);
                q.add(null);
                while(!q.isEmpty()){
                    Node currNode=q.remove();
                    if(currNode==null){
                        System.out.println();
                        if(q.isEmpty()){
                            break;
                        }
                        else{
                            q.add(null);

                        }
                        
                        }
                        else{
                            System.out.print(currNode.data+ " ");
                            if(currNode.left !=null){
                                q.add(currNode.left);

                            }
                            if(currNode.right !=null){
                                q.add(currNode.right);
                            }
                        }
                        }

                    }
                }
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        return Math.max(lh,rh)+1;
    }
    public static int count(Node root){
        if(root==null){
            return 0;

        }
        int lc=count(root.left);
        int rc=count(root.right);
        return lc+rc+1;
    }
 public static int sum(Node root){
    if(root==null){
        return 0;

    }
    int ls=sum(root.left);
    int rs=sum(root.right);
    return ls+rs+root.data;
 }
 public static int dia1(Node root){
    if(root==null){
return 0;
    }
    int ld=dia1(root.left);
    int lh=height(root.left);
    int rh=height(root.right);
    int rd=dia1(root.right);
    int selfdia=lh+rh+1;
    return Math.max(selfdia,Math.max(ld,rd));
 }
      static class info{
        int dia;
        int ht;
        public info(int dia, int ht){
            this.dia=dia;
this.ht=ht;
        }
      }  
      public static info dia2(Node root){
        if(root==null){
            return new info(0,0);
        }
        info leftinfo=dia2(root.left);
        info rightinfo=dia2(root.right);
        int dia=Math.max(Math.max(leftinfo.dia,rightinfo.dia),leftinfo.ht+rightinfo.ht+1);
        int ht=Math.max(leftinfo.ht,rightinfo.ht)+1;
        return new info(dia,ht);

      }   
      public static boolean isIdentical(Node node,Node subroot){
        if(node==null|| subroot==null){
            return true;
        }
        else if(node==null|| subroot==null|| node.data!=subroot.data){
            return false;
        }
        if(!isIdentical(node.left,subroot.left)){
return false;
        }
        if(!isIdentical(node.right,subroot.right)){
            return false;
        }
        return true;
      } 
      public static boolean isSubtree(Node root, Node subroot){
        if(root==null){
            return false;

        }
        if(root.data==subroot.data){
            if(isIdentical(root,subroot)){
                return true;

            }

        }
        return isSubtree(root.left,subroot)|| isSubtree(root.right,subroot);

      }
      static class Infor{
        Node node;
        int hd;

        Infor(Node node, int hd){
            this.node=node;
            this.hd=hd;
        }
      }
      public static void Topview(Node root){
        Queue<Infor> q=new LinkedList<>();
        HashMap<Integer,Node> map=new HashMap<>();
        int min=0;
        int max=0;
        q.add(new Infor(root,0));
        q.add(null);
        while(!q.isEmpty()){
            Infor curr=q.remove();
            if(curr==null){
if(q.isEmpty()){
    break;

}
else{
    q.add(null);

}
            }
            else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd,curr.node);
                }
                if(curr.node.left!=null){
                    q.add(new Infor(curr.node.left,curr.hd-1));
                    min=Math.min(min,curr.hd-1);
                }
                if(curr.node.right!=null){
                    q.add(new Infor(curr.node.right,curr.hd+1));
                    max=Math.max(max,curr.hd+1);
                }
            }
        }
        for(int i=0; i<=max;i++){
            System.out.println(map.get(i).data + "");

        }
        System.out.println();
      }
      public static void klevel(Node root, int level, int k){
        if(root==null){
            return ;
        }
        if(level==k){
            System.out.print(root.data+ " ");
            return;
        }
        klevel(root.left,level+1,k);
        klevel(root.right,level+1,k);
      }
      public static Node lca(Node root, int n1, int n2){
        ArrayList<Node> path1=new ArrayList<>();
        ArrayList<Node> path2=new ArrayList<>();
        getpath(root,n1,path1);
        getpath(root,n2,path2);
        int i=0;
        for(;i<path1.size()&& i<path2.size();i++){
            if(path1.get(i)!=path2.get(i)){
                break;
            }

        }
        Node lca=path1.get(i-1);
        return lca;
        }
        public static boolean getpath(Node root,int n,ArrayList<Node>path){
if(root==null){
    return false;

}
path.add(root);
if(root.data==n){
    return true;
}
boolean foundleft=getpath(root.left,n,path);
boolean foundright=getpath(root.right,n,path);
if(foundleft|| foundright){
    return true;
        }
        path.remove(path.size()-1);
        return false;
    }
    // time complexity is O(n)for lca2and lca
    public static Node lca2(Node root, int n1, int n2){
        if(root==null){
            return null;}
            if(root.data==n1 ||root.data==n2){
                return 
                 root;

            }
            Node leftlca=lca2(root.left,n1,n2);
            Node rightlca=lca2(root.right,n1,n2);
            if(rightlca==null){
                return leftlca;
            }


            if(leftlca==null){
                return rightlca;
            }
            return root;
        }
    
      public static int mindistance(Node root, int n1, int n2){
        Node lca= lca2(root,n1,n2);
        int dist1=lcaDist(lca,n1);
        int dist2=lcaDist(root,n2);
        return dist1 + dist2;

      }
      public static int lcaDist(Node root, int n){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;

        }
        int leftDist=lcaDist(root.left,n);
        int rightDist=lcaDist(root.right,n);
        if(leftDist==-1 && rightDist==-1){
            return-1;
        }
        else if(leftDist==-1){
            return rightDist+1;
        }
        else{
            return leftDist+1;
        }

        }
      public static int kAnsestor(Node root, int n, int k){
        if(root==null){
            return -1;

        }
        if(root.data==n){
            return 0;

        }
        int leftDist=kAnsestor(root.left,n,k);
            int rightDist=kAnsestor(root.right,n,k);
            if(leftDist==-1 && rightDist==-1){
                return -1;
            }   
            int max=Math.max(leftDist,rightDist);
            if(max+1==k){
System.out.println(root.data);
            }
            return max+1;

            }
        
      public static int sumtree(Node root){
        if(root==null){
            return 0;
        }
        int ls=sumtree(root.left);
        int rs=sumtree(root.right);
        int data=root.data;
        root.data=ls+rs;
        return data+root.data;
      }
public static int transform(Node root){
    if(root==null){
        return 0;
    }
    int leftchild=transform(root.left);
    int rightchild=transform(root.right);
    int data=root.data;
    int newleft=root.left==null ? 0: root.left.data;

    int newright=root.right==null ? 0: root.right.data;
    root.data=newleft+leftchild+newright+rightchild;
return data;
}
public static void preorder(Node root){
    if(root==null){
        return;
    }
    System.out.print(root.data+" ");
    preorder(root.left);
    preorder(root.right);
    }


    
    public static void main(String[] argd){
      /*  int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        Binarytree tree=new Binarytree();
        Node root=tree.buildtree(nodes);
        //tree.preorder(root);
        //tree.inOrder(root);
        //tree.postOrder(root);
        tree.LevelOrder(root);*/
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);

       // System.out.println(dia2(root).ht);
         // System.out.println(dia2(root).dia);
       /*   Node subroot=new Node(2);
          subroot.left=new Node(4);
            subroot.right=new Node(5);*/
            //Topview(root);
           // int k=3;
//klevel(root,1,k);
    
   // System.out.println(kAnsestor(root,5,1));
    // System.out.println(sumtree(root));
  //  transform(
      //  root
   // );
    //preorder(root);
        }
     }

