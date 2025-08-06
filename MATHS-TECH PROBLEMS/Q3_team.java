/* You are conducting a sports event and you want to divide all the registered players equally into teams.
Given the total number of players and the number of players required per team, calculate:
The total number of teams that can be formed
The number of players who will be left out (not fitting into any team)
Input Format

The first line contains an integer totalPlayers
The second line contains an integer playersPerTeam */

//code
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();
        int rema = sc.nextInt();
        int a = total/rema;
        int b = total%rema;
        System.out.println("Total teams formed: "+a);
        System.out.println("Players left out: "+b);
    }
}