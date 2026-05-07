package br.com.sistemabiblioteca.biblioteca.strategy;

public class EstrategiaAluno implements EstrategiaEmprestimo {
    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }
}