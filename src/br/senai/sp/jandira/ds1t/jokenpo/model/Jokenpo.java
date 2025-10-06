package br.senai.sp.jandira.ds1t.jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {

    int escolhaDoJogador;
    int escolhaDoComputador;
    String resposta;
    boolean continuar = true;

    Scanner leitor = new Scanner(System.in);
    Random random = new Random();

    public void obterEscolhas(){


        System.out.println("-------------------------------");
        System.out.println("*** Vamos jogar Jokenpô! ****");
        System.out.println("-------------------------------");
        System.out.println("Escolha uma opção: ");
        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("-------------------------------");
        System.out.print("Digite sua escolha: ");
        escolhaDoJogador = leitor.nextInt();
        escolhaDoComputador = random.nextInt(3) + 1;


        System.out.println("");
        System.out.println("Você escolheu: " + escolhaDoJogador);
        System.out.println("O computador escolheu: " + escolhaDoComputador);
        System.out.println("");

        calcularResultadoDoJogo();
    }

    public void calcularResultadoDoJogo() {

        if (escolhaDoJogador == escolhaDoComputador) {
            System.out.println("*** E M P A T E ***");
        } else if (escolhaDoJogador == 1 && escolhaDoComputador == 3) {
            System.out.println("*** V O C Ê   V E N C E U ***");
        } else if (escolhaDoJogador == 2 && escolhaDoComputador == 1) {
            System.out.println("*** V O C Ê   V E N C E U ***");
        } else if (escolhaDoJogador == 3 && escolhaDoComputador == 2) {
            System.out.println("*** V O C Ê   V E N C E U ***");
        } else {
            System.out.println("*** V O C Ê   P E R D E U ***");
        }


        System.out.println("");
        System.out.println("Jogar Novamente (S/N)?");
        resposta = leitor.next();
        System.out.println("");


        if (!resposta.equalsIgnoreCase("S")) {
            continuar = false;
            System.out.println("Até Logo!!");
        }

    }


}
