package com.example;

import java.util.Scanner;

public class Vogais {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Vogais vog = new Vogais();
        int qtdVogais = vog.countVowels(s);
        System.out.println("Quantidade de vogais: "+qtdVogais);
        sc.close();

    }
    public Integer countVowels(String s){
        int tamanho = s.length();
        int contVogais =0;
        for(int i = 1;i<tamanho;i++ ){
            char caracter = s.charAt(i);
            if (caracter=='a' || caracter=='e' || caracter=='i' || caracter=='o' || caracter=='u') {
                contVogais++;
            }
        }
        return contVogais;
    }
}
