/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package redes.appcalculadora;

/**
 *
 * @author Leandro
 */
public class AplicarBanco {
    //A taxa de juros anual 

    private static final double TAXA_ANUAL_CDB = 0.10; // 10% ao ano
    private static final double TAXA_ANUAL_LCI = 0.08; // 10% ao ano

    // Método para calcular o rendimento e aplicar o valor em CDB
    public void aplicarCDB(double valorInvestido, int meses) {
        if (valorInvestido <= 0) {
            System.out.println("Erro: O valor a ser investido deve ser positivo.");
            return;
        }

        double taxaMensal = Math.pow((1 + TAXA_ANUAL_CDB), (1.0 / 12.0)) - 1;// Converte a taxa anual para mensal
        // Calcula o rendimento mês a mês
        double valorFinal = valorInvestido;
        System.out.println("\n--- Projeção de Rendimento (CDB) ---");
        System.out.printf("Taxa de Juros Anual: %.2f%%\n", TAXA_ANUAL_CDB * 100);
        for (int i = 1; i <= meses; i++) {
            valorFinal = valorFinal * (1 + taxaMensal);
            System.out.printf("Mês %d: Saldo com rendimento: R$ %.2f\n", i, valorFinal);
        }
    }

    // Método para calcular o rendimento e aplicar o valor em LCI
    public void aplicarLCI(double valorInvestido, int meses) {
        if (valorInvestido <= 0) {
            System.out.println("Erro: O valor a ser investido deve ser positivo.");
            return;
        }

        // Converte a taxa anual para mensal
        double taxaMensal = Math.pow((1 + TAXA_ANUAL_LCI), (1.0 / 12.0)) - 1;

        // Calcula o rendimento mês a mês
        double valorFinal = valorInvestido;
        System.out.println("\n--- Projeção de Rendimento (LCI) ---");
        System.out.printf("Taxa de Juros Anual: %.2f%%\n", TAXA_ANUAL_LCI * 100);
        for (int i = 1; i <= meses; i++) {
            valorFinal = valorFinal * (1 + taxaMensal);
            System.out.printf("Mês %d: Saldo com rendimento: R$ %.2f\n", i, valorFinal);
        }
    }
}
