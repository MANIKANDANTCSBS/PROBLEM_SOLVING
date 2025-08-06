/* You visit an ATM and enter an amount to withdraw. The ATM works as follows:
If the amount is a multiple of 100, the ATM checks if 100-rupee notes are available.
If 100-rupee notes are available, it allows any amount in multiples of 100.
If 100-rupee notes are not available, it only allows withdrawals in multiples of 500.
If the entered amount doesn’t satisfy the condition, it shows:
Enter amount in multiples of 500
Input Format

The first line contains an integer amount — the amount the user wants to withdraw.
The second line contains a string noteStatus — either "available" or "not available" indicating the availability of 100-rupee notes.*/

//code
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        sc.nextLine();
        String noteStatus = sc.nextLine();
        if(amount %100 ==0 && noteStatus.equals("available"))
        {
            System.out.println("Amount "+amount+" can be withdrawn");
        }
        else if( amount%500==0 && noteStatus.equals("not available"))
        {
            System.out.println("Amount "+amount+" can be withdrawn");
        }
        else
        {
            System.out.println("Enter amount in multiples of 500");
        }
    }
}