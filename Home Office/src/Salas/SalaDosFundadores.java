package Salas;

import java.util.Scanner;

public class SalaDosFundadores extends Salas{

    public SalaDosFundadores(){

        setNome("NOME: Sala dos fundadores");
        setDescricao("DESCRIÇÃO: Nesta sala você vai conhecer os fundadores do JAVA");
    }


    @Override
    public void exibirConteudo(){
        Scanner fundadoress = new Scanner(System.in);
        System.out.println(getNome());
        System.out.println(getDescricao());

        System.out.println("você está prestes a conhcer o Green Team ");
        fundadoress.nextLine();
        System.out.println("JAMES GOSLING, conhecido como o PAI do JAVA");
        fundadoress.nextLine();
        System.out.println("MIKE SHERIDAN, responsavel pelo desenvolvimento de negocios");
        fundadoress.nextLine();
        System.out.println("PATRICK NAUGHTON, responsavel pela primeira implementação");
        fundadoress.nextLine();

        System.out.println("outros membros que contribuiram para a evolução do JAVA");
        fundadoress.nextLine();
        System.out.println("Ed Frank");
        System.out.println("Arthur van Hoff");
        System.out.println("Bill Joy");
        System.out.println("Jonathan Payne");
        System.out.println("Frank Yellin");
        System.out.println("Tim Lindholm");

    }
}
