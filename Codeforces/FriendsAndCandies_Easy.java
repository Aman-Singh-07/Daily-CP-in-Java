// https://codeforces.com/problemset/problem/1538/B

import java.util.Scanner;
class Solution{
    public static void main(String[] args){
        Scanner fs=new Scanner(System.in);
        int t=fs.nextInt();
        while(t-->0){
            int n=fs.nextInt();
            int[] arr=new int[n];
            long sum=0;
            for(int i=0;i<n;i++){
                arr[i]=fs.nextInt();
                sum+=arr[i];
            }
            if(sum%n!=0){
                System.out.println(-1);
            }else{
                int count=0;
                long avg=sum/n;
                for(int i=0;i<n;i++){
                    if(arr[i]>avg) count++;
                }
                System.out.println(count);
            }
        }
    }
}
