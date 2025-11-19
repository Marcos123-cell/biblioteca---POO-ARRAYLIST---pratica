package Programa;

import Dominio.Biblioteca;

import java.util.Scanner;

public class bibliotecaTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca bt = new Biblioteca("Biblioteca do Marcos");

        System.out.println("\nBem-vindo a biblioteca do Marcos\uD83D\uDCD6!");

        while(true){

            System.out.println("Digite o nome do livro que deseja ou digite (1) para finalizar o pedido:");
            String nomeLivro = sc.nextLine();

            if(nomeLivro.equalsIgnoreCase("1")){
                System.out.println("\nFinalizando..");
                break;
            }

            bt.addLivro(nomeLivro);
        }

        bt.listarLivros();
    }
}
