package lab3;

import java.util.Scanner;

public class CCS3100_Grade {

	public static void main(String[] args) {
		Scanner read = new Scanner (System.in);
		double matricNum, assessment1, assessment2, labAssignment, finalExam;
		double grade1, grade2, gradeLab, gradeFinal, sum;
		System.out.println("Please Enter your Matric Number");
		matricNum = read.nextDouble();
		System.out.print("Please Enter assessment 1 marks: ");
		assessment1 = read.nextDouble();
		System.out.print("Please Enter assessment 2 marks: ");
		assessment2 = read.nextDouble();
		System.out.print("Please Enter Lab Assignment marks: ");
		labAssignment = read.nextDouble();
		System.out.print("Please Enter final exam marks: ");
		finalExam = read.nextDouble();
		grade1 = (assessment1/100)*15;
		grade2 = (assessment2 / 100) * 20;
		gradeLab = (labAssignment / 100) * 35;
		gradeFinal = (finalExam / 100) * 30;
		
		sum = (grade1 + grade2 + gradeLab + gradeFinal) ;
		String formattedLab = String.format("%.2f", gradeLab);
		
		System.out.printf("Your total mark for CSC3100 ("+ grade1 + "+" + grade2 + "+" + formattedLab + "+" + gradeFinal + ") is " + sum);
	}

}
