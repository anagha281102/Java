package Assignment4Q2;

//e. Implement equals and equalsIngoreCase methods [do not use in-built methods of String class]

import java.util.Scanner;


public class Checkequals{
    public static void main(String[] args){

    System.out.println("Kindly Include all cases int the string:");
    System.out.println();

    Scanner myobj1 = new Scanner(System.in);    //first create object of scanner class
    Scanner myobj2 = new Scanner(System.in);

    String str1 = myobj1.next();      //assigned the value of scanner class object to a variable.
    String str2 = myobj2.next();

    //  ()next : to get 1 word-without spaces

    //  ()nextline : will take whole line, including spaces goof for string sentences.

    System.out.println(str1);
    System.out.println(str2);

    //equals()

    System.out.println("using equals: "+ str1.equals(str2));

    System.out.println("using ignoreCaseEquals: "+ str1.equalsIgnoreCase(str2));


    myobj1.close();
    myobj2.close();
    }
}

// anaghashinde@Anaghas-MacBook-Air Strings % javac Checkequals.java
// anaghashinde@Anaghas-MacBook-Air Strings % java Checkequals
// Include all cases int the string
// Anagha
// Shinde
// Anagha
// Shinde
// using equals: false
// using ignoreCaseEquals: false