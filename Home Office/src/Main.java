import Salas.SalaDasVersoes;
import Salas.SalaDeCuriosidades;
import Salas.SalaDosFundadores;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner salas = new Scanner(System.in);


        System.out.println("Bem Vindo ao museu da programação");

        int escolha = -1;
        while (escolha != 0) {
            System.out.println("Escolha uma sala para entrar");
            System.out.println("1 - Sala dos Fundadores");
            System.out.println("2 - Sala das Versões");
            System.out.println("3 - Sala das Curiosidades");
            System.out.print("Digite o número da sala: ");

            escolha = salas.nextInt();
            salas.nextLine();



            if (escolha == 1) {
                SalaDosFundadores fundadores = new SalaDosFundadores();
                fundadores.exibirConteudo();
                System.out.println(" Pressione Enter para voltar para o menu");
                salas.nextLine();

            } else if (escolha == 2) {
                SalaDasVersoes versoes = new SalaDasVersoes();
                versoes.exibirConteudo();
                System.out.println(" Pressione Enter para voltar para o menu");
                salas.nextLine();

            } else if (escolha == 3) {
                SalaDeCuriosidades curiosidades = new SalaDeCuriosidades();
                curiosidades.exibirConteudo();
                System.out.println(" Pressione Enter para voltar para o menu");
                salas.nextLine();

            }
        }
    }
}










//        SalaDeCuriosidades curiosidades = new SalaDeCuriosidades();
//        curiosidades.exibirConteudo();
//
//
//        System.out.println("Escolha uma sala para visitar");
//        System.out.println("1 - Sala dos Fundadores");
//        System.out.println("2 - Sala das Versões");
//        System.out.println("3 - Sala das Curiosidades");
//
//
//
//       while (escolha != 0)
//
//
//        int opcoes = salas.nextInt();
//
//        int escolha = salas.nextInt();