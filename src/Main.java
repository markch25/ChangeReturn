/*;
 * CHANGE RETURN PROGRAM
 * User enters a cost and amount of money tendered. Program will figure out change
 * and coin demonimations
 */

import java.util.*;

public class Main 
{

	public static void main(String[] args) 
	{
		double purchaseAmount, tenderedAmount, changeAmount;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter purchase total: ");
		purchaseAmount = sc.nextDouble();
		
		System.out.print("Enter amount tendered: ");
		tenderedAmount = sc.nextDouble();
		do
		{
			System.out.println("Insufficient funds for transaction. Please enter a higher payment.");
			System.out.print("Enter amount tendered: ");
			tenderedAmount = sc.nextDouble();
		} while(tenderedAmount < purchaseAmount);
		
		changeAmount = tenderedAmount - purchaseAmount;
		
		System.out.printf("Purchase total: $" + "%,.2f", purchaseAmount);
		System.out.println();
		System.out.printf("Tendered cash: $" + "%,.2f", tenderedAmount);
		System.out.println();
		System.out.printf("Change: $" + "%,.2f", changeAmount);
		System.out.println();
		
		//Algorithm to divide up change amount into dollars and coins
		double dollar = 1.0, quarter = 0.25, dime = 0.10, nickel = 0.05, penny = 0.01, differenceAmount = 0.0;
		int dollarCount, quarterCount, dimeCount, nickelCount, pennyCount;
		
		dollarCount = (int)(changeAmount / dollar);
		differenceAmount = changeAmount - (dollarCount * dollar);
		
		quarterCount = (int)(differenceAmount / quarter);
		differenceAmount = differenceAmount - (quarterCount * quarter);
		
		dimeCount = (int)(differenceAmount / dime);
		differenceAmount = differenceAmount - (dimeCount * dime);
		
		nickelCount = (int)(differenceAmount / nickel);
		differenceAmount = differenceAmount - (nickelCount * nickel);
		
		pennyCount = (int)Math.round(differenceAmount / penny);
		
		
		// Let user know how they will receive their change
		System.out.println("Change received in " + dollarCount + " dollars, " + quarterCount + " quarters, " + dimeCount + " dimes, " +
		nickelCount + " nickels, and " + pennyCount + " pennies.");
	} // end main
	
}
