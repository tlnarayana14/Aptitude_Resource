package Previously_Asked_Coding_Question;

//Subset Sum 
/*
Given an array and a target value we need to print all subsets ,
such that the sum of elements of subset equal to given target
Ex :- I/P 
n = 8 Array = {3,4,-7,1,3,3,1,-4} trg = 7
O/P
[3, 4]
[3, 4, -7, 1, 3, 3]
[1, 3, 3]
[3, 3, 1]
*/

//O(N^2) TC
import java.util.*;
class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for(int i=0;i<n;i++)A[i]=sc.nextInt();
        int k = sc.nextInt();
        List<List<Integer>> L = new ArrayList<>();
        for (int i=0;i<n;i++) 
        {
            ArrayList<Integer> temp = new ArrayList<>();
            int sum = 0;
            for (int j=i;j<n;j++) 
            {
                temp.add(A[j]);
                sum += A[j];
                if (sum == k) 
                {
                    L.add(new ArrayList<>(temp));
                }
            }
        }
        for(List<Integer> p:L)
        {
            for(int y:p)System.out.print(y+" ");
            System.out.println();
        }
    }
}