package br.com.mfre;

/**
 * @author matheus.fre
 */

import java.util.Scanner;

public class Notas {
    private Scanner scanner;

    public Notas(Scanner scanner){
        this.scanner = scanner;
    }

    public void leituraNotas(Calculadora notas){
        System.out.print("Digite a nota da primeira prova: ");
        notas.setNum1(scanner.nextFloat());

        System.out.print("Digite a nota da segunda prova: ");
        notas.setNum2(scanner.nextFloat());

        System.out.print("Digite a nota da terceira prova: ");
        notas.setNum3(scanner.nextFloat());

        System.out.print("Digite a nota da quarta prova: ");
        notas.setNum4(scanner.nextFloat());
    }
}
