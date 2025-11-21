package exceptionHandling;

import java.util.Scanner;

public class DivideByZero{

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			
			System.out.println("Enter Num 1");
			int num1 = sc.nextInt();
			System.out.println("Enter Num 2");
			int num2 = sc.nextInt();
		
//			float result = num1/num2;
//			System.out.print("The division of "+num1+" and "+num2+" is: "+result);
			
//			try will throw an exception automatically if we don't write it
			
			if (num2 == 0) {
				throw new NegativeSalaryException("error") ;//throw exception manually
			} else {
				float result = num1/num2;
				System.out.print("The division of "+num1+" and "+num2+" is: "+result);
			}
			
			
		}catch(NegativeSalaryException e){
			System.out.println(e);
			System.out.println("Divide By Zero Error");
			
		}

	}

}
