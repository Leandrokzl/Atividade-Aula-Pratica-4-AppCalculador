/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package redes.appcalculadora;

import java.util.Scanner;

/**
 *
 * @author Leandro
 */
public class AppCalculadora {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Usuario usuario1 = new Usuario();
        OperacoesBasicas operacoesBasica = new OperacoesBasicas();
        AplicarBanco aplicacao = new AplicarBanco();

        boolean continuarPrincipal = true;

        System.out.print("Digite seu Primeiro nome: ");
        usuario1.setNome(entrada.next());
        System.out.println("-----------Bem-Vindo " + usuario1.getNome() + "------------------");

        while (continuarPrincipal) {
            System.out.println("-----Esse App E Uma Calculadora---------------------------------");
            System.out.println("-voce quer Fazer calculo simples----------opcao 1---------------");
            System.out.println("-voce quer Fazer calculo De Investimento--opcao 2---------------");
            System.out.println("-voce quer Sair da Calculadora------------opcao 3---------------");

            int opcaoMain = entrada.nextInt();
            switch (opcaoMain) {
                case 1:
                    boolean continuarCalculadora = true;
                    while (continuarCalculadora) {
                        System.out.println("\n----------------------------------");
                        System.out.println("Selecione uma opção:");
                        System.out.println("1. Soma Dois Valores");
                        System.out.println("2. Subitrair Dois Valores");
                        System.out.println("3. Multiplicar");
                        System.out.println("4. Dividir");
                        System.out.println("5. Potenciacao");
                        System.out.println("6. Raiz Quadrada");
                        System.out.println("7. Voltar");
                        System.out.println("----------------------------------");

                        int opcao = entrada.nextInt();
                        double num1, num2, resultado;

                        switch (opcao) {
                            case 1:
                                System.out.print("Digite o primeiro valor: ");
                                num1 = entrada.nextDouble();
                                System.out.print("Digite o segundo valor: ");
                                num2 = entrada.nextDouble();
                                resultado = operacoesBasica.somar(num1, num2);
                                System.out.printf("Resultado: %.2f\n", resultado);
                                break;
                            case 2:
                                System.out.print("Digite o primeiro valor: ");
                                num1 = entrada.nextDouble();
                                System.out.print("Digite o segundo valor: ");
                                num2 = entrada.nextDouble();
                                resultado = operacoesBasica.subtrair(num1, num2);
                                System.out.printf("Resultado: %.2f\n", resultado);
                                break;
                            case 3:
                                System.out.print("Digite o primeiro valor: ");
                                num1 = entrada.nextDouble();
                                System.out.print("Digite o segundo valor: ");
                                num2 = entrada.nextDouble();
                                resultado = operacoesBasica.multiplicar(num1, num2);
                                System.out.printf("Resultado: %.2f\n", resultado);
                                break;
                            case 4:
                                System.out.print("Digite o primeiro valor: ");
                                num1 = entrada.nextDouble();
                                System.out.print("Digite o segundo valor: ");
                                num2 = entrada.nextDouble();
                                resultado = operacoesBasica.dividir(num1, num2);
                                if (!Double.isNaN(resultado)) {
                                    System.out.printf("Resultado: %.2f\n", resultado);
                                }
                                break;
                            case 5:
                                System.out.print("Digite a base: ");
                                num1 = entrada.nextDouble();
                                System.out.print("Digite o expoente: ");
                                num2 = entrada.nextDouble();
                                resultado = operacoesBasica.potenciacao(num1, num2);
                                System.out.printf("Resultado: %.2f\n", resultado);
                                break;
                            case 6:
                                System.out.print("Digite o número para calcular a raiz quadrada: ");
                                num1 = entrada.nextDouble();
                                resultado = operacoesBasica.raizQuadrada(num1);
                                // Verifica se o resultado não é um erro
                                if (!Double.isNaN(resultado)) {
                                    System.out.printf("O resultado é: %.2f\n", resultado);
                                }
                                break;
                            case 7:
                                continuarCalculadora = false;
                                break;
                            default:
                                System.out.println("Opção inválida. Por favor, tente novamente.");
                                break;
                        }
                    }
                    break;
                case 2:
                    boolean continuarInvestimento = true;
                    while (continuarInvestimento) {
                        System.out.println("\n----------------------------------");
                        System.out.println("Selecione uma opção:");
                        System.out.println("1. CDB (10% ao ano)");
                        System.out.println("2. LCI (8% ao ano)");
                        System.out.println("3. Voltar");
                        System.out.println("----------------------------------");

                        int opcao = entrada.nextInt();
                        switch (opcao) {
                            case 1:
                                System.out.print("Digite o valor a ser investido em CDB: ");
                                double valorCDB = entrada.nextDouble();
                                System.out.print("Digite o número de meses: ");
                                int mesesCDB = entrada.nextInt();
                                aplicacao.aplicarCDB(valorCDB, mesesCDB);
                                break;
                            case 2:
                                System.out.print("Digite o valor a ser investido em LCI: ");
                                double valorLCI = entrada.nextDouble();
                                System.out.print("Digite o número de meses: ");
                                int mesesLCI = entrada.nextInt();
                                aplicacao.aplicarLCI(valorLCI, mesesLCI);
                                break;
                            case 3:
                                continuarInvestimento = false;
                                break;
                            default:
                                System.out.println("Opção inválida. Por favor, tente novamente.");
                                break;
                        }
                    }
                    break;
                case 3:
                    continuarPrincipal = false;
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
                    break;
            }
        }
        System.out.println("Programa encerrado. Até a próxima!");
        entrada.close();
    }
}
