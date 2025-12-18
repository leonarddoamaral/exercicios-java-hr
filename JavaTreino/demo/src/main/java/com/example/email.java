package com.example;

import java.util.Scanner;

public class email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        email em = new email();
        String endereco = sc.nextLine();
        if (em.isValidEmail(endereco)) {
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
        sc.close();
    }
    public boolean isValidEmail(String em){
        if (em.contains("@") && em.contains(".")) {
            return true;             
        }
        else{
            return false;
        }
        
    }
}
