package lab4;

import java.util.Scanner;

public class TuitionFee {

	public static void main(String[] args) {
		Scanner read = new Scanner (System.in);
		
		String code, courseName = "name";
		int semester, credit, semFees, creditFees;
		int total = 0;
		
		System.out.print("Code Program: ");
		code = read.next();
		System.out.print("Semester No: ");
		semester = read.nextInt();
		System.out.print("Credit Hours Registered: ");
		credit = read.nextInt();
		
		if (code.equalsIgnoreCase("MCS")) {
			creditFees = 250;
			courseName = "Master of Computer Science";
			if(semester == 1) {
				semFees = 1250;
				total = (credit * creditFees) + semFees;
				
			}
			else {
				semFees = 1000;
				total = (credit * creditFees) + semFees;
			}
		}
		else if (code.equalsIgnoreCase("ME")) {
			creditFees = 250;
			courseName = "Master of Environment";
			if(semester == 1) {
				semFees = 1400;
				total = (credit * creditFees) + semFees;
				
			}
			else {
				semFees = 1100;
				total = (credit * creditFees) + semFees;
			}
		}
		else if (code.equalsIgnoreCase("MPM")) {
			creditFees = 275;
			courseName = "Master in Plantation Management";
			if(semester == 1) {
				semFees = 1250;
				total = (credit * creditFees) + semFees;
				
			}
			else {
				semFees = 1000;
				total = (credit * creditFees) + semFees;
			}
		}
		else if (code.equalsIgnoreCase("MEOH")) {
			creditFees = 350;
			courseName = "Master of Environmental and Occupational Health";
			if(semester == 1) {
				semFees = 1250;
				total = (credit * creditFees) + semFees;
				
			}
			else {
				semFees = 1000;
				total = (credit * creditFees) + semFees;
			}
		}
		
		System.out.println("-------------------------------------------------------------- ");
		System.out.println("Master Program: "+ courseName);
		System.out.println("Semester No: "+ code);
		System.out.println("Credit Hours: "+ credit);
		System.out.println("Total Tuition Fees: RM"+ total);
		
		
	}

}
