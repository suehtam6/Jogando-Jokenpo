package br.senai.sp.jandira.ds1t.jokenpo.model;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class JokenpoApp {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        Jokenpo jokenpo = new Jokenpo();

        String reiniciarJogo;

        do {
            jokenpo.obterEscolhas();

            System.out.println("-------------------------------");
            System.out.println("Jogar Novamente? (S/N)");

            reiniciarJogo = leitor.nextLine().trim().toLowerCase();
        }while (reiniciarJogo.equals("s"));
        System.out.println("----------------------");
        System.out.println("Até a proxima!!");
        System.out.println("----------------------");
        leitor.close();



    }


}