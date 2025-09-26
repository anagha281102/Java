package Assignment4Q2;

//d. Shift characters of the String to left
//left or right shift 
// A n a g h a 
//n a g h a A


import java.util.Scanner;

public class Movetoleft{

    public static void main(String[] args){

    Scanner myobj1 = new Scanner(System.in);

    String str1 = myobj1.next();

    if (str1.length() >= 1){
        String shifted = str1.substring(1, str1.length()) + str1.charAt(0);

        System.out.println("The shifted " + str1 + " is " + shifted);
    }
    else {
        System.out.println("The shifted " + str1 + " is " + str1);
    }

    myobj1.close();

    }
}
