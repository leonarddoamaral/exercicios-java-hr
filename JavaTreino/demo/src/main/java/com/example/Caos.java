package com.example;

import java.util.Scanner;

public class Caos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase = sc.nextLine();
        Caos c = new Caos();
        String result = c.reverseWords(frase);
        System.out.println(result);
        sc.close();
    }

    public String reverseWords(String frase) {
        String[] palavras = frase.split("\\s+");//diz pro programa que eu quero usar como delimitador 1 ou + espaços vazios
        StringBuilder fraseInvertida = new StringBuilder();

        int contagem = palavras.length;
        for(int i=contagem-1;i>=0;i--){
            fraseInvertida.append(palavras[i]).append(" ");
        }
        return fraseInvertida.toString().trim();//trim serve para tirar o espaço do começo e do fim da string.

    }

}
