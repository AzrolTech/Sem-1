//This project is to develop simple programs using primitive data types
//Name: Mohamad Azrol Bin Mohd Azman
package javaEquation;

import java.util.Scanner;

public class JavaProjects {

	public static void main(String[] args) {
			
			Scanner read= new Scanner (System.in);
		
			// 1) The Average of three integers
			double average;
			int int1, int2, int3, sum, totalInt = 3;
			System.out.println("Please input 3 integers");
			int1 = read.nextInt();
			int2 = read.nextInt();
			int3 = read.nextInt();
			sum = int1 + int2 + int3;
			average = sum / totalInt;
			System.out.println("The average of 3 integers is "+average);
			
			// 2) The sale price of an original price and discount percentage
			double sale, price;
			int discount;
			System.out.println("Please input original price and discount percentage");
			price = read.nextDouble();
			discount = read.nextInt();
			sale = price * (100-discount)/100;
			System.out.println("The Sale price of the item is RM"+sale);
			
			// 3) Convert the weight of a parcel given in pounds into kg
			double pound, kg;
			final double FORMULA = 0.45359;
			System.out.println("Please input the weight of a parcel in pounds");
			pound = read.nextDouble();
			kg = pound * FORMULA;
			System.out.println("The parcel's weight in kg is "+kg+"Kg");
				
			// 4) Calculating BMI
			double bmi, weight, height;
			System.out.println("Please input your weight in kg and height in meter");
			weight = read.nextDouble();
			height = read.nextDouble();
			bmi = weight / (height*height);
			System.out.println("Your BMI is "+bmi);
			
	}

}
