package lab4;

import java.util.Scanner;

public class MThemePark {

	public static void main(String[] args) {
		Scanner read = new Scanner (System.in);
		
		int age, ticketCharge;
		String parkType;
		
		System.out.println("Please enter your age and the type of park");
		age = read.nextInt();
		parkType = read.next();
		
		if (age < 3) {
			if (parkType.equalsIgnoreCase("ThemePark")) {
				ticketCharge = 0;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if(parkType.equalsIgnoreCase("WaterPark")){
				ticketCharge = 7; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if (parkType.equalsIgnoreCase("Both")){
				ticketCharge = 5; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
		}
		else if (age < 13) {
			if (parkType.equalsIgnoreCase("ThemePark")) {
				ticketCharge = 10;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if(parkType.equalsIgnoreCase("WaterPark")){
				ticketCharge = 15; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if (parkType.equalsIgnoreCase("Both")){
				ticketCharge = 20; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
		}
		else if (age < 21) {
			if (parkType.equalsIgnoreCase("ThemePark")) {
				ticketCharge = 20;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if(parkType.equalsIgnoreCase("WaterPark")){
				ticketCharge = 25; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if (parkType.equalsIgnoreCase("Both")){
				ticketCharge = 40; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
		}
		else if (age < 55) {
			if (parkType.equalsIgnoreCase("ThemePark")) {
				ticketCharge = 25;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if(parkType.equalsIgnoreCase("WaterPark")){
				ticketCharge = 30; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if (parkType.equalsIgnoreCase("Both")){
				ticketCharge = 45; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
		}
		else if(age >= 55) {
			if (parkType.equalsIgnoreCase("ThemePark")) {
				ticketCharge = 10;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if(parkType.equalsIgnoreCase("WaterPark")){
				ticketCharge = 15; 
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
			else if (parkType.equalsIgnoreCase("Both")){
				ticketCharge = 20;
				System.out.println("The ticket charge is RM"+ ticketCharge);
			}
		}

	}

}
