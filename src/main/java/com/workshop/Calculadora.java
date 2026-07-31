package com.workshop;

/**
 * Classe responsável por realizar operações matemáticas e de cálculo.
 */
public class Calculadora {

    /** Limite mínimo de preço para aplicação do desconto. */
    private static final double LIMITE_DESCONTO = 100.0;

    /** Taxa aplicada com o desconto de 10%. */
    private static final double TAXA_DESCONTO = 0.9;

    /** Taxa de imposto aplicada (27%). */
    private static final double TAXA_IMPOSTO = 0.27;

    /**
     * Soma dois números inteiros.
     *
     * @param a Primeiro valor
     * @param b Segundo valor
     * @return A soma de a e b
     */
    public int soma(final int a, final int b) {
        return a + b;
    }

    /**
     * Calcula o valor do preço com desconto se superar o limite mínimo.
     *
     * @param preco Preço original
     * @return Preço final recalculado
     */
    public double calcularDesconto(final double preco) {
        if (preco > LIMITE_DESCONTO) {
            return preco * TAXA_DESCONTO;
        }
        return preco;
    }

    /**
     * Calcula o imposto sobre um determinado valor.
     *
     * @param valor Valor base
     * @return O valor do imposto
     */
    public double calcularImposto(final double valor) {
        return valor * TAXA_IMPOSTO;
    }

    /**
     * Calcula o fatorial de um número inteiro.
     *
     * @param n Número para o cálculo
     * @return Resultado do fatorial
     */
    public int fatorial(final int n) {
        int resultado = 1;

        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }
}