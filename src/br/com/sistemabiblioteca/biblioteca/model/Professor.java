package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.strategy.EstrategiaProfessor;

public class Professor extends Usuario {
    public Professor(String nome) {
        super(nome, new EstrategiaProfessor());
    }

    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }
}
