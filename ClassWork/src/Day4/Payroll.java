package Day4;

import Day3.Employee;
import Day3.SalariedEmployee;

public class Payroll {

	public static void displayGross(Employee e)
	{
		System.out.println("Gross salary for the month :" + e.calculateGross());
	}
	
	public static void displayNet(SalariedEmployee e)
	{
		System.out.println("Net Salary for the month :" + e.calculateNet());
	}

}
