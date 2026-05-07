package br.com.sistemabiblioteca.biblioteca.strategy;

public class EstrategiaProfessor implements EstrategiaEmprestimo {
    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }
}