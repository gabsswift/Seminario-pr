package com.workshop;

public class Calculadora {

    private static final double LIMITE_DESCONTO = 100.0;
    private static final double TAXA_DESCONTO = 0.9;
    private static final double TAXA_IMPOSTO = 0.27;

    private int x;

    public int soma(int a, int b) {
        return a + b;
    }

    public double calcularDesconto(double preco) {
        if (preco > LIMITE_DESCONTO) {
            return preco * TAXA_DESCONTO;
        }

        return preco;
    }

    public double calcularImposto(double valor) {
        return valor * TAXA_IMPOSTO;
    }

    public int fatorial(int n) {
        int resultado = 1;

        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
}
