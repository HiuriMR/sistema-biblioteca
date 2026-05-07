package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.strategy.EstrategiaAluno;

public class Aluno extends Usuario {
    public Aluno(String nome) {
        super(nome, new EstrategiaAluno());
    }

    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }
}
