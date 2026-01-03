package br.com.mfre;

/**
 * @author
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Calculadora media = new Calculadora();
        Notas notas = new Notas(scanner);

        notas.leituraNotas(media);
        media.calcMedia();
        float resultadoMedia = media.getMedia();

        System.out.println("A média final é: " + resultadoMedia);
    }
}