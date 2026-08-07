/*
You are given an array of integers, arr,
and an integer k. Your task is to find and print the maximum number in
each contiguous window of size k.
Sample test case 1:
Input:
arr = [1, 3, -1, -3, 5, 3, 6, 7] k=3
Output:
[3, 3, 5, 5, 6, 7]
 */
import java.util.*;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(),i,k,j;
        int[] A = new int[n];
        for(i=0;i<n;i++)A[i]=sc.nextInt();
        k = sc.nextInt();
        int[] wnd = new int[n-k+1];
        for(i=0;i<wnd.length;i++)
        {
            int mx_val = Integer.MIN_VALUE;
            for(j=i;j<(i+k);j++)
            {
                if(A[j]>mx_val)mx_val = A[j];
            }
            wnd[i]=mx_val;
        }
        for(int h:wnd)System.out.print(h+" ");
        System.out.println();
    }
}