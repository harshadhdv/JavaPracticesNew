package Strings1;
//17. Compare Two Strings
//Compare two strings using:
//- ==
//- equals()
//- equalsIgnoreCase()
//- compareTo()
//String 1: Java
//String 2: java
//Explain the result of each comparison
public class CompareStrings {
    public static void main(String[] args){
        String str1 = "Java" ;
        String str2 = "java" ;
        System.out.println("== : " + (str1==str2));
        System.out.println("equals() : " + str1.equals(str2));
        System.out.println("equalsIgnoreCase() : " + str1.equalsIgnoreCase(str2));
        System.out.println("compareTo() : " + str1.compareTo(str2));
    }
}
