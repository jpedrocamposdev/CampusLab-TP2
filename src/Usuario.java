// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.io.Serializable;

public abstract class Usuario implements Serializable {

    private String matricula;
    private String nome;
    private String email;
    private boolean ativo;

    public Usuario(String matricula, String nome, String email, boolean ativo) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.ativo = ativo;
    }

    public abstract String getPerfil();

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ") - " + getPerfil();
    }
}
