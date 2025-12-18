package com.example;
import java.util.Scanner;

public class palindromo {

    public boolean isPalindrome(String polimeString) {
        String mundoInvertido = new StringBuilder(polimeString).reverse().toString();
        if (polimeString.equals(mundoInvertido)) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        palindromo poli = new palindromo();
        Scanner sc = new Scanner(System.in);
        String polimeString = sc.nextLine();
        boolean isPalindromeResult = poli.isPalindrome(polimeString);
        if (isPalindromeResult) {
            System.out.println("true");
        } else {
            System.out.println("False");
        }
        sc.close();
    }

}
