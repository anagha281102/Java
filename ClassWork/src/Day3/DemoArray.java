package Day3;

import java.util.Arrays;
import Day1.Date;
//import Day1.Date1;

public class DemoArray {

	public static void main(String[] args) {
		int [] arr = new int [4];
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		System.out.println(Arrays.toString(arr));
		
		for(int i =0 ; i< arr.length;i++)
		{
			System.out.println(arr[i] * arr[i]);
		}
		//date type var : collection
		for(int i : arr)
		{
			System.out.println(i * i);
		}
		
		Date [] dates = new Date[2];
		dates[0] = new Date();
		dates[1] = new Date();
		dates[0].setDate(1, "Sept", 2000);
		dates[1].setDate(2, "Sept", 2000);
		
		for(Date dt : dates)
		{
			dt.displayDate();
		}
		
//		int a [] = {1,2,3,45};
//		Date1 d [] = {new Date1(12, "Aug", 1990), new Date1()};
	}

}
