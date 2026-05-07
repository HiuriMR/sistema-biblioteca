package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.observer.Observador;
import br.com.sistemabiblioteca.biblioteca.strategy.EstrategiaEmprestimo;

public abstract class Usuario implements Observador {
    private String nome;
    private EstrategiaEmprestimo estrategia;

    public Usuario(String nome, EstrategiaEmprestimo estrategia) {
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
        this.estrategia = estrategia;
    }

    public String getNome() {
        return nome;
    }

    public int getLimiteEmprestimos() {
        return estrategia.getLimiteEmprestimos();
    }

    // Pode trocar a estratégia em tempo de execução
    public void setEstrategia(EstrategiaEmprestimo estrategia) {
        this.estrategia = estrategia;
    }

    @Override
    public void atualizar(String mensagem){
        System.out.println("Notificação para " + nome + ": " + mensagem);
    }

}
