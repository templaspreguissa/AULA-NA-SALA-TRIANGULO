package aulatriangulo;

import java.util.Scanner;

public class AulaTriangulo {

    public static void main(String[] args) {
        // Cria o leitor para capturar o que o usuário digita
        Scanner leitor = new Scanner(System.in);

        // Cria o objeto triângulo
        Triangulo t1 = new Triangulo();

        // Interação com o usuário para o primeiro cateto
        System.out.print("Digite o valor do primeiro cateto (c1): ");
        double valorC1 = leitor.nextDouble();
        t1.setC1(valorC1);

        // Interação com o usuário para o segundo cateto
        System.out.print("Digite o valor do segundo cateto (c2): ");
        double valorC2 = leitor.nextDouble();
        t1.setC2(valorC2);

        // Processamento do cálculo
        double resultadoHipotenusa = t1.calculahipotenusa();

        // Saída do resultado formatada com duas casas decimais
        System.out.printf("A hipotenusa do triângulo é: %.2f\n", resultadoHipotenusa);

        // Fecha o leitor para liberar recursos
        leitor.close();
    }

}