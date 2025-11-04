package lab3;

import java.util.Scanner;
public class ReceiptPayment {

	public static void main(String[] args) {
		Scanner read =  new Scanner (System.in);
		String itemName1, itemName2;
		int itemQuantity1, itemQuantity2;
		double itemPrice1, itemPrice2, amount1, amount2, subTotal, tax, serviceCharge, total;
		System.out.print("Item 1 : ");
		itemName1 = read.nextLine();
		System.out.print("Quantity : ");
		itemQuantity1 = read.nextInt();
		System.out.print("Unit Price : RM");
		itemPrice1 = read.nextDouble();
		amount1 = itemPrice1 * itemQuantity1;
		System.out.print("Item 2 : ");
		itemName2 = read.next();
		System.out.print("Quantity : ");
		itemQuantity2 = read.nextInt();
		System.out.print("Unit Price : RM");
		itemPrice2 = read.nextDouble();
		amount2 = itemPrice2 * itemQuantity2;
		
		System.out.println("\nItem 1 : "+ itemName1);
		System.out.println("Quantity : " + itemQuantity1);
		System.out.println("Unit Price : RM"+ itemPrice1);
		System.out.println("Amount : RM" + amount1);
		System.out.println("*****************************");
		
		System.out.println("Item 2 : "+ itemName2);
		System.out.println("Quantity : " + itemQuantity2);
		System.out.println("Unit Price : RM"+ itemPrice2);
		System.out.println("Amount : RM" + amount2);
		
		subTotal = amount1 + amount2;
		tax = 0.06 * subTotal;
		serviceCharge = 0.1 * subTotal;
		total = subTotal + tax + serviceCharge;
		
		String formattedTax = String.format("%.2f", tax);
		String formattedTotal = String.format("%.2f", total);
		
		System.out.println("\nSubtotal : RM" + subTotal);
		System.out.println("Government Tax : RM" + formattedTax);
		System.out.println("Service Charge : RM" + serviceCharge);
		
		System.out.print("\nTotal : RM" + formattedTotal);
		
	}

}
