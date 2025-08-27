package Salas;

import java.util.Scanner;

public class  SalaDeCuriosidades extends Salas {

    public SalaDeCuriosidades(){
        setNome("NOME: curisodades do java");
        setDescricao("DESCRIÇÃO: Conheça alguns fatos e curiosidades do java");
        setAnoCriacao(1995);

    }


    @Override
    public void exibirConteudo() {
        System.out.println(getNome());
        System.out.println(getDescricao());

        Scanner curiosidadess = new Scanner(System.in);

        System.out.println("Java nasceu como projeto 'Oak', em 1991, na Sun Microsystems.");
        curiosidadess.nextLine();

        System.out.println("O nome 'Java' veio de uma marca de café,após terem que mudar o nome as pressas.");
        curiosidadess.nextLine();

        System.out.println("O mascote Duke foi criado por Joe Palrang nos anos 90.");
        curiosidadess.nextLine();

        System.out.println("Satélites e sistemas espaciais usam Java por ser estável e confiável.");
        curiosidadess.nextLine();

        System.out.println("Desenvolvido pela Sun Microsystems, depois comprado pela Oracle.");
        curiosidadess.nextLine();

        System.out.println("o JAVA foi criado em " + getAnoCriacao());




    }
}
