/* You are given two integers. Your task is to determine which number is greater and print it.
If both numbers are equal, print a message stating that both are equal.
Input Format

The first line contains an integer a
The second line contains an integer b */


//code
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a>b)
        {
            System.out.println(a+" is greater");
        }
        else if(b>a)
        {
            System.out.println(b+" is greater");
        }
        else
        {
            System.out.println("Both are equal");
        }
    }
}