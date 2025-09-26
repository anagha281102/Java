package Assignment4Q2;

// Check if String is upper case

import java.util.Scanner;

public class Check_uppercase {

	public static void main(String[] args){

		Scanner myobj1 = new Scanner(System.in);

		String str1 = myobj1.next();

		System.out.println("The input: "+str1);

		if (str1.equals(str1.toUpperCase())){
			System.out.println("The string is in Upper case.");
		}
		else {
			System.out.println("The string is not in Upper case.");

	}
		myobj1.close();
	}

}


	