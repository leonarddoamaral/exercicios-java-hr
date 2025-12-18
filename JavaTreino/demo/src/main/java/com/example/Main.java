package com.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int r=0;
        for(int i = 1; r < n;i++){
            r = k*i;
            System.out.print(r+" ");
        }
        sc.close();
    }
}