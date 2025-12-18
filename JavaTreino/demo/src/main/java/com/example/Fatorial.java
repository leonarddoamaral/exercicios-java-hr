package com.example;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Fatorial fat = new Fatorial();
        Scanner sc = new Scanner(System.in);
        int n;
        
        do {
           n = sc.nextInt(); 
        } while (n<=0);
        long result = fat.faorial(n);

        System.out.println(result);     
        sc.close();  
    }

    public long faorial(int n){
        long r =n;
        for(int i=n-1;i>1;i--){
             r = r*i;
        }
        return r;

    }
}
