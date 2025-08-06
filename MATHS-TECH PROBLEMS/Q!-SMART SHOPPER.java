/*You went shopping and bought 3 different items. You are given:
The cost of each item
The quantity of each item
You also have a budget.
Write a program to:
Calculate the total bill before tax.
Add 10% tax to get the final bill.
Check if the final bill is within the budget or exceeds it.
Input Format

The first line contains two integers: cost1 quantity1

The second line contains two integers: cost2 quantity2

The third line contains two integers: cost3 quantity3

The fourth line contains one integer: budget */


//CODE
public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cost1 = sc.nextInt();
        int quantity1 = sc.nextInt();
        int cost2 = sc.nextInt();
        int quantity2 = sc.nextInt();
        int cost3 = sc.nextInt();
        int quantity3 = sc.nextInt();
        int budget = sc.nextInt();
        int tot = (cost1 * quantity1) + (cost2 * quantity2) + (cost3 * quantity3);
        int totTax = tot + tot/10;
        System.out.printf("Total (Before Tax): %.2f%n" ,(float)tot);
        System.out.printf("Total (After Tax): %.2f%n" , (float)totTax);
        if (budget >= totTax) {
            System.out.println("Within Budget");
        }
        else {
            System.out.println("Over Budget");
        }
    }
}