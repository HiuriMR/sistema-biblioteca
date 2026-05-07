package br.com.sistemabiblioteca.biblioteca.strategy;

public class EstrategiaVIP implements EstrategiaEmprestimo {
    @Override
    public int getLimiteEmprestimos() {
        return 10;
    }
}