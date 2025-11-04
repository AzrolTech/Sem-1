package lab3;

import java.util.Scanner;

public class GratuityRate {

	public static void main(String[] args) {
		Scanner read = new Scanner (System.in);
		int gratuityRate;
		double subTotal, gratuity, total;
		System.out.print("Enter the subtotal and gratuity rate ");
		subTotal = read.nextDouble();
		gratuityRate = read.nextInt();
		
		gratuity = (gratuityRate/100.0) * subTotal;
		total = gratuity + subTotal;
		System.out.println("The Gratuity is $"+ gratuity + " and total is $"+ total);
		

	}

}
