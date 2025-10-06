package br.senai.sp.jandira.ds1t.jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {

    int escolhaDoJogador;
    int escolhaDoComputador;
    String respostaDoJogador;
    String respostaDoComputador;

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

        exibirPorExtenso();
    }

    public void exibirPorExtenso(){


        if (escolhaDoJogador == 1) {
            respostaDoJogador = "Pedra";
        } else if (escolhaDoJogador == 2) {
            respostaDoJogador = "Papel";
        } else {
            respostaDoJogador = "Tesoura";
        }

        if (escolhaDoComputador == 1) {
            respostaDoComputador = "Pedra";
        } else if (escolhaDoComputador == 2) {
            respostaDoComputador = "Papel";
        } else {
            respostaDoComputador = "Tesoura";
        }

        System.out.println("");
        System.out.println("Você escolheu: " + respostaDoJogador);
        System.out.println("O computador escolheu: " + respostaDoComputador);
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


    }


}
