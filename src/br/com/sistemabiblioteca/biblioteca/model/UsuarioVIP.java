package br.com.sistemabiblioteca.biblioteca.model;

import br.com.sistemabiblioteca.biblioteca.strategy.EstrategiaVIP;

public class UsuarioVIP extends Usuario {
    public UsuarioVIP(String nome) {
        super(nome, new EstrategiaVIP());
    }
}
