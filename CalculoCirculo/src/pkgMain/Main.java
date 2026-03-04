package pkgMain;

import pkgCirculo.Circulo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Circulo circulo = new Circulo();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o raio desse circulo: ");
        circulo.setRaio(scanner.nextFloat());

        System.out.println(circulo.exibirCalculo());

    }


}
