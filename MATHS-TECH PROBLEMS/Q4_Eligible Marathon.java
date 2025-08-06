/* You are organizing a city marathon event. Each participant must be at least 18 years old, and their fitness score must be 60 or more to be eligible.
Given a participant's age and fitness score, determine if they are eligible.
Input Format

The first line contains an integer age
The second line contains an integer fitnessScore */

// code
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan= new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        if(a>=18 && b>=60)
        {
            System.out.println("Eligible for marathon");
        }
        else
        {
            System.out.println("Not eligible for marathon");
        }
    }
}