/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package redes.appcalculadora;

/**
 *
 * @author Leandro
 */
public class OperacoesBasicas {

    public double somar(double num1, double num2) {
        return num1 + num2;
    }

    public double subtrair(double num1, double num2) {
        return num1 - num2;
    }

    public double multiplicar(double num1, double num2) {
        return num1 * num2;
    }

    public double dividir(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("Erro: Divisão por zero não é permitida.");
            return Double.NaN; // Retorna um valor especial para indicar erro
        }
        return num1 / num2;
    }

    public double potenciacao(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    public double raizQuadrada(double num1) {
        if (num1 < 0) {
            System.out.println("Erro: Não é possível calcular a raiz quadrada de um número negativo.");
            return Double.NaN;
        }
        return Math.sqrt(num1);
    }
}
