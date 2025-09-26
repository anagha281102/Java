package Assignment4Q2;

//2. Strings
//a. Check if two Strings are anagram
//b. Count no of upper case/lower case/special char in a String
//c. Check if String is upper case
//d. Shift characters of the String to left
//e. Implement equals and equalsIngoreCase methods [do not use in-built methods of String class]

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {

		String s1="eat";
		String s2="ate";
		checkAnagram(s1,s2);
				
	}

	public static boolean checkAnagram(String s1,String s2){
		//boolean isAnagram=true;
		
		if (s1.length()!=s2.length())
		{ //isAnagram=false;
			return false;
		}
		
		
	char arr1[]=s1.toCharArray(); 	 // Converts this string to a new character array.
	char arr2[]=s2.toCharArray();   
	
	Arrays.sort(arr1);
	Arrays.sort(arr2);
	
	System.out.println(Arrays.equals(arr1, arr2));
	
	return true ;
	
	
	
//	int i=1;
//	
//	for(char c : arr1)
//	{
//		if (arr1[i]!=arr2[i])
//		{
//			isAnagram=false;
//	    }
//	 i++;
//	 if(i==3)
//		 break;
//   }
//	return isAnagram;
	
 }
}