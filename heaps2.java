/*import java.util.*;
public class heaps2 {
    public static void heapify(int arr[],int i,int size){
        int left=2*i+1;
        int right=2*i+2;
        int maxidx=i;
        if(left<size && arr[left]>arr[maxidx]){
            maxidx=left;
        }
        if(right<size && arr[right]>arr[maxidx]){
            maxidx=right;
    }
    if(maxidx!=i){
        //swap
        int temp=arr[i];
        arr[i]=arr[maxidx];
        arr[maxidx]=temp;
        heapify(arr,maxidx,size);
    }
    
}
public static void heapsort(int arr[]){
    int n=arr.length;
    for(int i=n/2-1;i>=0;i--){
        heapify(arr,i,n);
    }
    for(int i=n-1;i>0;i++){
        int temp=arr[0];
        arr[0]=arr[i];
        arr[i]=temp;
        heapify(arr,0,i);
    }

}
public static void main(String[] arfs){
    int arr[]={1,2,4,5,3};
    heapsort(arr);
    for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]+" ");
    }
    
}

}*/import java.util.*;
public class heaps2 {
static class Point implements Comparable<Point>{
int x; int y; int distsq; int idx;
public Point(int x,int y,int distsq,int idx){
    this.x=x;
    this.y=y;
    this.distsq=distsq;
    this.idx=idx;

}
@Override
public int compareTo(Point p2){
    return this.distsq-p2.distsq;
}
}
    // Heapify function
    public static void heapify(int arr[], int i, int size) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int maxidx = i;

        if (left < size && arr[left] > arr[maxidx]) {
            maxidx = left;
        }

        if (right < size && arr[right] > arr[maxidx]) {
            maxidx = right;
        }

        if (maxidx != i) {
            // Swap
            int temp = arr[i];
            arr[i] = arr[maxidx];
            arr[maxidx] = temp;

            // Heapify the affected subtree
            heapify(arr, maxidx, size);
        }
    }

    // Heap Sort
    public static void heapsort(int arr[]) {
        int n = arr.length;

        // Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n);
        }

        // Extract elements one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Heapify reduced heap
            heapify(arr, 0, i);
        }
    }
public static void heapify(int arr[]){
    
}
    public static void main(String[] args) {
       /* int arr[] = {1, 2, 4, 5, 3};

        heapsort(arr);

        System.out.println("Sorted Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
       int pts[][]={{3,3},{5,-1},{-2,4}};
       int k=2;
       PriorityQueue<Point>pq=new PriorityQueue<>();
       for(int i=0;i<pts.length;i++){
        int distsq=pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];
        pq.add(new Point(pts[i][0],pts[i][1],distsq,i));
       }
       for(int i=0;i<k;i++){
        System.out.println("C"+pq.remove().idx);
       }*/
      int ropes[]={2,3,3,4,6};
      PriorityQueue<Integer>pq=new PriorityQueue<>();
    for(int i=0;i<ropes.length;i++){
        pq.add(ropes[i]);

    }
    int cost=0;
    while(pq.size()>1){
        int min=pq.remove();
        int min2=pq.remove();
        cost += min+min2;
        pq.add(min+min2);

    }
    System.out.println(" Minimum cost of connecting N ropes is:"+ cost);

    }}