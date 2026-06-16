import java.util.*;
public class greedy {
   /*  public static void main(String args[]){
        int start[]= {1,3,0,5,8,5};
        int end[]={2,1,3,2,6,4};
         int activities[][]=new int [start.length][3];
        for(int i=0; i<start.length; i++){
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];
        }
        // lambda function to sort the activities by end time very important
        Arrays.sort(activities,
            Comparator.comparingDouble(o -> o[2]));
        int maxact=0;
        ArrayList<Integer> ans=new ArrayList<>();
        maxact=1;
        ans.add(activities[0][0]);
        int LastEnd=activities[0][2];
        for(int i=0; i<start.length; i++){
if(activities[i][1]>=LastEnd){
    maxact++;
    ans.add(activities[i][0]);
    LastEnd=activities[i][2];

}
        }
        System.out.println("max activities: "+maxact);
        for(int i=0;i<ans.size();i++){
            System.out.println("A"+ans.get(i)+" ");
        }
        System.out.println();


    }
    
}
public static void main(String[] args){
    int val[]={60,100,120};
    int weight[]={10,20,30};
    int W=50;
    double ratio[][]=new double[val.length][2];
    for (int i=0; i<val.length;i++){
        ratio[i][0]=i;
        ratio[i][1]=val[i]/(double)weight[i];

    }
    //assending order par nikala hai decending mai convert karne ke reverse loop lagana hai
    Arrays.sort(ratio,Comparator.comparingDouble(o -> o[1]));
    int capacity=W;
    int finalval=0;
    for(int i=ratio.length -1;i>=0;i--){
        int idx=(int) ratio[i][0];
        if(weight[idx]<=capacity){
            finalval += val[idx];
            capacity -= weight[idx];

        }
        else{
            finalval +=ratio[i][1]*capacity;
            capacity=0;
            break;
        }
    }
    System.out.println("final value is " +finalval + " ");


}
}
public static void main(String[] args){
    int A[]={1,4,7,8};
    int B[]={2,3,5,6};
    Arrays.sort(A);
    Arrays.sort(B);
    int minDiff=0;
    for(int i=0;i<A.length;i++){
        minDiff += Math.abs(A[i]-B[i]);
    }
    System.out.println("min diff is "+minDiff);
    }
}
public static void main(String[] args){
    int pairs[][]={{5,24},{39,60},{5,28},{27,40},{50,90}};
    Arrays.sort(pairs,Comparator.comparingDouble(o -> o[1]));
    int chainLen=1;
    int chainEnd=pairs[0][1];//last selected pair end or chain end
    for(int i=1;i<pairs.length;i++){
        if(pairs[i][0]>chainEnd){
            chainLen++;
            chainEnd=pairs[i][1];

        }
    }
    System.out.print("max pairs is"+ chainLen);

}
}
public static void main(String[] args){
Integer coins[]={1,2,5,10,20,50,100,200,500,2000};
Arrays.sort(coins,Comparator.reverseOrder());
int countofcoins=0;
double amt=908647987;
ArrayList<Integer> ans=new ArrayList<>();
for(int i=0;i<coins.length;i++){
    if(coins[i]<=amt){
        while(coins[i]<=amt){
            countofcoins++;
            ans.add(coins[i]);
            amt -= coins[i];

        }
    }
}
System.out.println("count of coins is "+countofcoins);
for(int i=0;i<ans.size();i++){
    System.out.print(ans.get(i)+" ");
}

}}

static class Job{
    int deadline;
    int id;
    int profit;
    Job(int i,int d, int p){
id=i;
deadline=d;
profit=p;
    }
}
public static void main(String[] args){
int  jobinfo[][]={{4,20},{1,10},{1,40},{1,30}};
ArrayList<Job> jobs=new ArrayList<>();
for(int i=0;i<jobinfo.length;i++){
    jobs.add(new Job(i,jobinfo[i][0],jobinfo[i][1]));

}
Collections.sort(jobs,(obj1,obj2)-> obj2.profit-obj1.profit);//decending order
ArrayList<Integer> seq=new ArrayList<>();
int time=0;
for(int i=0;i<jobs.size();i++){
    Job curr=jobs.get(i);
    if(curr.deadline>time){
        seq.add(curr.id);
        time++;
    }
}
System.out.println("max jobs"+ seq);
for(int i=0;i<seq.size();i++){
    System.out.print(seq.get(i)+" ");
}
System.out.println();
}}*/
//chocola problem
public static void main(String[] args){
int n=4,m=6;
Integer costver[]={2,1,3,1,4};
Integer costhor[]={4,1,2};
Arrays.sort(costver,Comparator.reverseOrder());
Arrays.sort(costhor,Comparator.reverseOrder());
int h=0,v=0;
int hp=1,vp=1;
int cost=0;
while(h<costhor.length && v<costver.length){
    if(costhor[h]>costver[v]){
        cost += costhor[h]*vp;
        hp++;
        h++;

    }
    else{
        cost += costver[v]*hp;
        vp++;
        v++;

    }
}
while(h<costhor.length){
    cost += costhor[h]*vp;
    hp++;
    h++;}
while(v<costver.length){
    cost += costver[v]*hp;
    vp++;
    v++;}
}}
    // chapter over .