package Salas;

import java.util.Scanner;

public class SalaDasVersoes extends Salas {


    public SalaDasVersoes (){

        setNome("NOME: sala das versões do java");
        setDescricao("DESCRIÇÃO: nesta sala vamos conheçer as versções do java");

    }

    @Override
    public void exibirConteudo() {
        Scanner versoess = new Scanner(System.in);
        System.out.println(getNome());
        System.out.println(getDescricao());

        versoess.nextLine();
        System.out.println("O Java tem várias versões, mas as mais usadas e importantes são 8, 11, 17, 21");
        System.out.println("Essas são as chamadas versões LTS (suporte de longo prazo)");
        System.out.println("ou seja, a Oracle dá mais atenção e atualizações pra elas, então são ótimas pra empresas ou projetos");

        versoess.nextLine();
        System.out.println("Além disso, tem versões intermediárias como 18, 19, 20, 22 e 23");
        System.out.println("mas o suporte dura menos tempo.");


    }
}
