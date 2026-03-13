import java.util.*;
class le_26{
    public  static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        HashSet<Integer> set=new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        System.out.println(set.size());
    }
}