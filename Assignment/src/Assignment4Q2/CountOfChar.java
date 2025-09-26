package Assignment4Q2;

//b. Count no of upper case/lower case/special char in a String


public class CountOfChar {


	public static void main(String[] args) {
		
		int lower = 0;
		int upper= 0;
		int special= 0;
		
		String s1 = " Hello World 123 & # ";
		
		for (int i = 0; i<s1.length(); i++) {
			char c = s1.charAt(i);
			if (Character.isLowerCase(c)){
				lower++;
			}
			else if (Character.isUpperCase(c)){
				upper++;
			}
			else  {
				special++;
			}
		}
		System.out.println("Count of lower: " + lower);
		System.out.println("Count of upper: " + upper);
		System.out.println("Count of special: " + special);

	}

}