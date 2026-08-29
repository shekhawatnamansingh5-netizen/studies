/*import java.util.*;
public class anothergraph {
    static class Edge{
        int src;
        int dest;
    public Edge(int s, int d){
    this.src=s;
    this .dest=d;
    }}
    public static void createGraph(ArrayList<Edge>[]graph){
    for(int i=0;i<graph.length;i++){
        graph[i]=new ArrayList<>();
    }
    graph[0].add(new Edge(0,2));
    graph[0].add(new Edge(0,1));
    graph[1].add(new Edge(1,3));
    graph[2].add(new Edge(2,3));


    }
    public static boolean iscycle(ArrayList<Edge>[]graph){
        boolean vis[]=new boolean[graph.length];
        boolean stack[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                if(iscycleutil(graph, i ,vis,stack)){
                    return true;
                }
            }
        } return false;
    }
    public static boolean iscycleutil(ArrayList<Edge>[]graph,int curr, boolean vis[],boolean stack[]){
        vis[curr]=true;
        stack[curr]=true;
    for(int i=0;i<graph[curr].size();i++){
    Edge e=graph[curr].get(i);
    if(stack[e.dest]){
        return true;

    }
    if(!vis[e.dest]&&iscycleutil(graph,e.dest,vis,stack)){
        return true;
    
    }}
    stack[curr]=false;
    return false;
    
    }
    public static void main(String[] args){
        int V=4;
        ArrayList<Edge>[]graph=new ArrayList[V];
        createGraph(graph);
        System.out.println(iscycle(graph));

    }
    
}
import java.util.*;
public class anothergraph{
    static class Edge{
        int src;
        int dest;
    public Edge(int s,int d){
        this.src=s;
        this.dest=d;}
    }
    public static void createGraph(ArrayList<Edge>[]graph){
        for(int i=0;i<graph.length;i++){
            graph[i]= new ArrayList<>();

        }
       /*graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));
        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));
        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));
        graph[0].add(new Edge(0,3));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));
        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));
        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));

    }
    public static void topsort(ArrayList<Edge>[]graph){//o(V+E)
        boolean vis[]=new boolean[graph.length];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<graph.length;i++){
            if(!vis[i]){
                topsortutil(graph,i,vis,s);

            }
        }
        while(!s.isEmpty()){
System.out.print(s.pop()+" ");
        }
    }
    public static void topsortutil(ArrayList<Edge>[]graph,int curr, boolean vis[],Stack<Integer>s){
        vis[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                topsortutil(graph,e.dest,vis,s);

            }
        }
        s.push(curr);

    }
    public static void calcindeg(ArrayList<Edge>graph[],int indeg[]){
        for(int i=0;i<graph.length;i++){
            int v=i;
            for(int j=0;j<graph[v].size();j++){
                Edge e=graph[v].get(j);
                indeg[e.dest]++;
            }
        }

    }
    public static void topsortka(ArrayList<Edge>graph[]){
        int indeg[]=new int[graph.length];
        calcindeg(graph,indeg);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<indeg.length;i++){
        if(indeg[i]==0){
            q.add(i);
        }
        }
        while(!q.isEmpty()){
            int curr=q.remove();
            System.out.print(curr+" ");
            for(int i=0;i<graph[curr].size();i++){
                Edge e=graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest]==0){
                    q.add(e.dest);
                }
            }
        } System.out.println();    }
        public static void printallpath(ArrayList<Edge>graph[],int src,int dest,String path){
            if(src==dest){
                 System.out.println(path+dest);
return;
            }
            for(int i=0;i<graph[src].size();i++){
                Edge e=graph[src].get(i);
                printallpath(graph,e.dest,dest,path+src);
            }
        }
  public static void main(String args[]){
int V=6;
ArrayList<Edge>[]graph=new ArrayList[V];
createGraph(graph);
/*System.out.print("dfs topological sort: ");
topsort(graph);
System.out.println();
System.out.print("bfs topological sort: ");
topsortka(graph);
printallpath(graph,5,1,"");

    }
}
import java.util.*;
public class anothergraph{
    static class Edge{
        int src;
        int dest;
        int wt;
    public Edge(int s, int d, int w){
        this.src=s;
        this.dest=d;
        this.wt=w;

    }}
public static void CreateGraph(ArrayList<Edge>graph[]){
    for(int i=0;i<graph.length;i++){
      graph[i]=new ArrayList<>();
    }
    graph[0].add(new Edge(0,1,2));
    graph[0].add(new Edge(0,2,4));
    graph[1].add(new Edge(1,3,7));
    graph[1].add(new Edge(1,2,1));
    graph[2].add(new Edge(2,4,3));
    graph[3].add(new Edge(3,5,1));
    graph[4].add(new Edge(4,3,2));
    graph[4].add(new Edge(4,5,5));

    
}
static class Pair implements Comparable<Pair>{
    int n;
    int path;
public Pair(int n,int path){
   this.n=n;
   this.path=path; 
}
@Override
public int compareTo(Pair p2){
    return this.path-p2.path;
}

}
public static void dijkstra(ArrayList<Edge>graph[],int src){
    int dist[]=new int [graph.length];
    for(int i=0;i<graph.length;i++){
        if(i!=src){
            dist[i]=Integer.MAX_VALUE;

        }
    }
    boolean vis[]=new boolean[graph.length];
    PriorityQueue<Pair>pq=new PriorityQueue<>();
    pq.add(new Pair(src,0));
    while(!pq.isEmpty()){
        Pair curr=pq.remove();
        if(!vis[curr.n]){
            vis[curr.n]=true;
for(int i=0;i<graph[curr.n].size();i++){
Edge e=graph[curr.n].get(i);
int u=e.src;
int v=e.dest;
int wt=e.wt;
if(dist[u]+wt<dist[v]){
    dist[v]=dist[u]+wt;
    pq.add(new Pair(v,dist[v]));
}
}
        }
    }
    for(int i=0;i<dist.length;i++){
        System.out.print(dist[i]+" ");}
        System.out.println();
    }
    public static void main(String [] ARGS){
        int V=6;
        ArrayList<Edge>graph[]=new ArrayList[V];
        CreateGraph(graph);
        int src=0;
        dijkstra(graph,src);

    }
}

import java.util.*;

public class anothergraph {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void CreateGraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 2, -4));
        graph[2].add(new Edge(2, 3, 2));
        graph[3].add(new Edge(3, 4, 4));
        graph[4].add(new Edge(4, 1, -1));
    }

    public static void bellmanford(ArrayList<Edge> graph[], int src) {

        int dist[] = new int[graph.length];
        int V = graph.length;

        // Initialize distances
        for (int i = 0; i < graph.length; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        // Bellman-Ford algorithm
        for (int i = 0; i < V - 1; i++) {

            for (int j = 0; j < graph.length; j++) {

                for (int k = 0; k < graph[j].size(); k++) {

                    Edge e = graph[j].get(k);

                    int u = e.src;
                    int v = e.dest;
                    int w = e.wt;

                    if (dist[u] != Integer.MAX_VALUE &&
                        dist[u] + w < dist[v]) {

                        dist[v] = dist[u] + w;
                    }
                }
            }
        }

        // Print shortest distances
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }

    public static void main(String[] ARGS) {

        int V = 5;

        ArrayList<Edge> graph[] = new ArrayList[V];

        CreateGraph(graph);

        bellmanford(graph, 0);
    }
}*/
import java.util.*;
public class anothergraph{
    static class Edge{
        int src; int dest;int wt;
public Edge(int s,int d,int w){
    this.src=s;
    this.dest=d;
    this.wt=w;
}
    }
public static void CreateGraph(ArrayList<Edge>graph[]){
    for(int i=0;i<graph.length;i++){
    graph[i]=new ArrayList<>();
    }
    graph[0].add(new Edge(0,1,10));
    graph[0].add(new Edge(0,2,15));
    graph[0].add(new Edge(0,3,30));
    graph[1].add(new Edge(1,0,10));
    graph[1].add(new Edge(1,3,40));
    graph[2].add(new Edge(2,0,15));
    graph[2].add(new Edge(2,3,50));
    graph[3].add(new Edge(3,1,40));
    graph[3].add(new Edge(3,2,50));
}
static class Pair implements Comparable<Pair>{
    int v; int cost;
    public Pair(int v,int c){
        this.v=v;
        this.cost=c;
    }
    @Override
public int compareTo(Pair p2){
    return this.cost-p2.cost;
}
}
public static void prims(ArrayList<Edge>graph[]){
    boolean vis[]=new boolean[graph.length];
    PriorityQueue<Pair>pq=new PriorityQueue<>();
    pq.add(new Pair(0,0));
    int finalcost=0;
    while(!pq.isEmpty()){
        Pair curr=pq.remove();
        if(!vis[curr.v]){
            vis[curr.v]=true;
            finalcost+=curr.cost;
        
        for(int i=0;i<graph[curr.v].size();i++){
Edge e=graph[curr.v].get(i);
pq.add(new Pair(e.dest,e.wt));
        }
    }
}
System.out.println("final(min) cost of MST ="+ finalcost);
}
public static void main(String[] ARGS) {

    int V = 5;

    ArrayList<Edge> graph[] = new ArrayList[V];

    CreateGraph(graph);
prims(graph);
}}