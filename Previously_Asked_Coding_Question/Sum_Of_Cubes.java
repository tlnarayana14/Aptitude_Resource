import java.util.Scanner;

/*
 * Given two integers, a and b, your task is to determine the sum of the cubes of
all numbers in the range from a to b.
sample test case
a = 4
b = 9
ouput: 1989
 */

//O(N) time complexity (Using a loop to find sum)
import java.util.*;
class Main
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(),i;
        int b = sc.nextInt(),tot = 0;
        for (i=a;i<=b;i++)tot+=(int)Math.pow(i,3);
        System.out.println(tot);
    }
}




//Optimal constant time(Using Mathematical formula)
import java.util.*;
class Main 
{
    static long CUBE(long n) 
    {
        long s = n*(n+1)/2;
        return s*s;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextInt();
        long b = sc.nextInt();
        int res = (int)(CUBE(b)-CUBE(a-1));
        System.out.println(res);
    }
}