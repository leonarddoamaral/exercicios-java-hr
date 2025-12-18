package com.example;

import java.util.Scanner;

public class login {
    public static void main(String[] args) throws InterruptedException {
        int tentativas = 3;
        int[] tempo = {60000, 120000,300000,600000 };
        int bloqueio = 0;
        String senha;
        String usuario;
        Scanner sc = new Scanner(System.in);
        login l = new login();
        Boolean entra;
        for (int i = 0; i < tentativas; i++) {
            if (i == (tentativas - 1)) {
                System.out.println("!ULTIMA TENTATIVA!");
            }
            System.out.println("Usuario: ");
            usuario = sc.nextLine();
            System.out.println("Senha:");
            senha = sc.nextLine();

            entra = l.correto(usuario, senha);
            if (entra) {
                System.out.println("Bem-vindo(a), " + usuario);
                i=tentativas+1;
            }

            else {
                System.out.println("Erro ao fazer login, tente novamente.");
                if (i == (tentativas - 1)) {
                    if (bloqueio>=4) {
                        System.out.println("Bloqueio da unidade");
                        break;
                    }
                    int min = tempo[bloqueio]/60000;

                    System.out.printf("penalidade %s min\n",min);
                    Thread.sleep(tempo[bloqueio]);
                    i = -1;
                    bloqueio +=1;

                }
            }

        }
        sc.close();
    }
    public Boolean correto(String usuario, String senha) {
        if (usuario.equals("Leo") && senha.equals("123")) {
            return true;
        } else {
            return false;
        }
    }
}
