package com.workshop;

public class usuario {

    public String nome;
    public String email;
    public String senha;
    public int idade;

    public usuario(String nome, String email, String senha, int idade) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.idade = idade;
    }

    public boolean podeAcessar() {
        return idade >= 16;
    }

    public String exibirInformacoes() {
        return "Nome: " + nome + ", Email: " + email + ", Idade: " + idade;
    }
}
