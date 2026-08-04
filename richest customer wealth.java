Question No: 1
Single File Programming Question
Compare the two strings that are given and check whether they are equal or not?

Equal means, they should have same characters in same order and it is case sensitive.



Hint:

Comparison of the strings can be done by using predefined equals(String arg1) method, which is defined in java.lang.String class.



Print true is they are equal else print false.

  

 

Input format :
Two string values are given as input

Output format :
Print true if the given two strings are equal.

Print false if the given two strings are not equal.

Sample test cases :
Input 1 :
bike
bike
Output 1 :
true
Header Snippet
123456
 import java.util.Scanner;class EqualityChecker{        static boolean isEqual( String input1,String input2 ){     // Write your code & return the answer
Fill your code here
Java (11)
theme
instruction
123
return input1.equals(input2);
Footer Snippet
123456789
    }        public static void main(String[] args){        Scanner scan=new Scanner(System.in);        String input1 = scan.next();        String input2=scan.next();        System.out.println(isEqual(input1,input2));    }} 
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
3
Times submitted
2
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Arrays
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 2
Single File Programming Question
Reverse the given input string, using predefined reverse() method.

Input format :
A string is given as input

Output format :
Print the reverse value of given string.

Sample test cases :
Input 1 :
bike
Output 1 :
ekib
Header Snippet
12345678
 import java.util.Scanner;class ReverseString{         static String  reverse( String input1){          // Write your code      // and return the answer 
Fill your code here
Java (11)
theme
instruction
12
 StringBuilder sb = new StringBuilder(input1);        return sb.reverse().toString();
Footer Snippet
1234567
    }    public static void main(String[] args){        Scanner scan=new Scanner(System.in);        String input1 = scan.next();        System.out.println(reverse(input1));    }}
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
8
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Arrays
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 3
Single File Programming Question
Given a string, return a new string made of 3 copies of the first 2 characters of the original string. 



The string may be of any length. 

If there are fewer than 2 chars, use whatever is there in the string.



Example

Consider the word "Student".

First two characters are "St". So, return "StStSt" as the answer.

Note that, input will not be an empty string.

Input format :
A string is given as input

Output format :
Print 3 copies of the first 2 chars of the given string.

Sample test cases :
Input 1 :
Student
Output 1 :
StStSt
Header Snippet
1234567
 import java.util.Scanner;class StringOperation{         static String extractFirstTwo( String input1){     // Write your code
Fill your code here
Java (11)
theme
instruction
12345678910
 String firstTwo;        if (input1.length() < 2) {            firstTwo = input1;        } else {            firstTwo = input1.substring(0, 2);        }        // Repeat it 3 times        return firstTwo + firstTwo + firstTwo;
Footer Snippet
1234567
    }    public static void main(String[] args){        Scanner scan=new Scanner(System.in);        String input1 = scan.next();        System.out.println(extractFirstTwo(input1)) ;    }}
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
3
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Arrays
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 4
Single File Programming Question
Given a string, return true if the first 2 characters in the given string, also appear at the end of the string.



Example 

Consider the string "edited".

Here, first 2 letters are "ed". Last two letters are "ed". Both are same. So, we need to return true in this case.

Input format :
A string is given as input

Output format :
Print true if the first 2 chars in the given string also appear at the end of the same string.

Sample test cases :
Input 1 :
edited
Output 1 :
true
Header Snippet
12345678
 import java.util.Scanner;class StringOperation{         static boolean firstTwoLastTwo(String input1){          // Write your code  
Fill your code here
Java (11)
theme
instruction
12345678
 if (input1.length() < 2) {            return input1.length() == 0 || input1.equals(input1);        }        String firstTwo = input1.substring(0, 2);        String lastTwo = input1.substring(input1.length() - 2);        return firstTwo.equals(lastTwo);
Footer Snippet
1234567
    }    public static void main(String[] args){        Scanner scan=new Scanner(System.in);        String input1 = scan.next();        System.out.println(firstTwoLastTwo(input1)) ;    }}
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
1
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Arrays
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 5
Single File Programming Question
Complete a method to find the number of vowels that are present in the given string.

The vowels in English are, 'a', 'e', 'i', 'o', 'u'.



Example:

Consider the word "program".

It has 2 vowels. So, return 2 as answer.



Input may be given in upper case or lower case and your program should work for both upper and lowercase words.

Input format :
A string value is given as input.

Output format :
Print the number of vowels in the given string.

Sample test cases :
Input 1 :
Abcde
Output 1 :
2
Header Snippet
123456
class CountTheVowels{        static int vowelsCount(String str){        //Write the code     
Fill your code here
Java (11)
theme
instruction
1234567891011121314
 int count = 0;        // Convert to lowercase to handle both cases        str = str.toLowerCase();        for (int i = 0; i < str.length(); i++) {            char ch = str.charAt(i);            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {                count++;            }        }        return count;
Footer Snippet
12345678
    }    public static void main(String s[]){        String str = new java.util.Scanner(System.in).nextLine();        System.out.println(vowelsCount(str));    }}     
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
1
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Operators
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 6
Single File Programming Question
Find the number of occurrences of a character in the given string.



Example:

Consider string "aababa" and character 'a'. 

In the given string, 'a' occurs 4 times. So, return 4 as answer.

Input format :
Two strings are given as input.

Output format :
Return the number of occurrences of the given character, in that string.

Sample test cases :
Input 1 :
aababa
a
Output 1 :
4
Header Snippet
123456
import java.util.Scanner;class FindOccurrenceOfChar{        static int numberOfOccurrence(String str, char c){       
Fill your code here
Java (11)
theme
instruction
123456789
int count = 0;        for (int i = 0; i < str.length(); i++) {            if (str.charAt(i) == c) {                count++;            }        }        return count;
Footer Snippet
123456789
}public static void main(String s[]){    Scanner sc = new Scanner(System.in);    String str = sc.next();    char c  = sc.next().charAt(0);    System.out.println(numberOfOccurrence(str, c));    } 
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
1
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Operators
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 7
Single File Programming Question
Write a method to print all the characters in the given input string, as explained below.



Print all the characters in same line separated by comma. 

Note that, last letter will not be followed by comma. 



Hint:

Split every letter including spaces and symbols and get in the form of character.



Example:

Consider the input: "Helloworld"

Expected output is: "H,e,l,l,o,w,o,r,l,d"

Input format :
A string value is given as input

Output format :
All the characters are printed in same line, separated by comma, except the last char.

Sample test cases :
Input 1 :
Veltech
Output 1 :
V,e,l,t,e,c,h
Header Snippet
1234567
import java.util.Scanner;class PrintCharacters{         static  void printCharsCommaSeparated(String input1 ){        // Just print the answer as expected         // no need to return anything here    
Fill your code here
Java (11)
theme
instruction
12345678
 for (int i = 0; i < input1.length(); i++) {            System.out.print(input1.charAt(i));                        // Print comma only if not the last character            if (i != input1.length() - 1) {                System.out.print(",");            }        }
Footer Snippet
123456789
    }    public static void main(String s[]){        Scanner sc = new Scanner(System.in);        String str = sc.next();        printCharsCommaSeparated(str);    }} 
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
1
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Operators
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 8
Single File Programming Question
Write a method to find the number of consonant that are present in the given string.



English language has 26 characters. Among them, the vowels are, 'a', 'e', 'i', 'o', 'u'.

All then remaining characters are called as consonant.



Example:

Consider the word "program". It has 5 consonants namely 'p', 'r', 'g', 'r', 'm'.



Input may be given in upper case or lower case and your program should work for both upper and lowercase words.

Input format :
A string value is given as input.

Output format :
Print the number of consonants present in the given string.

Sample test cases :
Input 1 :
Abcde
Output 1 :
3
Header Snippet
12345
class CountTheVowels{        static int vowelsCount(String str){   //Write the code here    
Fill your code here
Java (11)
theme
instruction
12345678910111213
int count = 0;        str = str.toLowerCase(); // normalize to lowercase        for (int i = 0; i < str.length(); i++) {            char ch = str.charAt(i);            // check if it's an alphabet character            if (ch >= 'a' && ch <= 'z') {                // check if it's NOT a vowel                if (!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {                    count++;                }            }        }        return count;
Footer Snippet
12345678
}public static void main(String s[]){    String str = new java.util.Scanner(System.in).nextLine();    System.out.println(vowelsCount(str));    }}     
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
1
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Operators
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 9
Single File Programming Question
You are given a string, design a method to find the first three characters in that string.



Example: 

Consider the string ‘Veltech'. The first three characters are 'Vel'.

Consider the string ‘1234567'. The first three characters are '123'. 

Consider the string ‘abc'. The first three characters are 'abc'.



Assumption:  

The input string will have minimum three characters in it. 

Input format :
A string value is given as input.

Output format :
Return the first three characters in that given input string.﻿

Sample test cases :
Input 1 :
VELTECH
Output 1 :
VEL
Header Snippet
123456
import java.util.Scanner;class FirstThree{     static String getFirstThree(String input1){                
Fill your code here
Java (11)
theme
instruction
1
   return input1.substring(0, 3);
Footer Snippet
123456789
    // Write your code here & return the answer        }    public static void main(String cmdArgs[]){        Scanner s = new Scanner(System.in);        String word = s.next();        System.out.println(getFirstThree(word));    } 
Status
Correct
Mark obtained
10/10
Hints used
0
Times compiled
9
Times submitted
1
Level
Easy
Question type
Single File Programming
Subject
MCQ
Topic
JAVA - FOP
Sub Topic
Arrays
Blooms taxonomy
Apply
Show testcase scores

Show solution

Question No: 10
Single File Programming Question
You are given a string, write a method to find the last three characters in that string.



Example: 

Consider the string ‘Veltech'. The last three characters are 'ech'. 

Consider the string ‘1234567'. The last three characters are '567'. 

Consider the string ‘abc'. The last three characters are 'abc'. 



Assumption:  

The input string will have minimum three characters in it. 

Input format :
A string value is given as input.

Output format :
Return the last three characters in the given input string.﻿

Sample test cases :
Input 1 :
VELTECH
Output 1 :
ECH
Header Snippet
123456
import java.util.Scanner;class StringOperation{    static String getlastThree(String input1){            
Fill your code here
Java (11)
theme
instruction
12
 int len = input1.length();        return input1.substring(len - 3);
Footer Snippet
4567891011
    public static void main(String cmdArgs[]){        Scanner s = new Scanner(System.in);        String word = s.next();        System.out.println(getlastThree(word));    }}     
Status
Correct
Mark obtained
10/