// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.io.Serializable;

public class Equipamento implements Serializable {

    private String patrimonio;
    private String nome;
    private String descricao;
    private String categoria;
    private SituacaoEquipamento situacao;

    public Equipamento(String patrimonio, String nome, String descricao, String categoria) {
        this.patrimonio = patrimonio;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.situacao = SituacaoEquipamento.DISPONIVEL;
    }

    public boolean estaDisponivel() {
        return situacao == SituacaoEquipamento.DISPONIVEL;
    }

    public void reservar() throws CampusLabException {
        if (situacao != SituacaoEquipamento.DISPONIVEL) {
            throw new CampusLabException("Equipamento indisponivel!");
        }
        situacao = SituacaoEquipamento.RESERVADO;
    }

    public void emprestar() throws CampusLabException {
        if (situacao != SituacaoEquipamento.RESERVADO) {
            throw new CampusLabException("O equipamento precisa estar reservado!");
        }
        situacao = SituacaoEquipamento.EMPRESTADO;
    }

    public void liberar() throws CampusLabException {
        if (situacao != SituacaoEquipamento.RESERVADO && situacao != SituacaoEquipamento.EMPRESTADO) {
            throw new CampusLabException("Equipamento nao esta reservado nem emprestado!");
        }
        situacao = SituacaoEquipamento.DISPONIVEL;
    }

    public void enviarParaManutencao() throws CampusLabException {
        if (!estaDisponivel()) {
            throw new CampusLabException("O equipamento precisa estar disponivel!");
        }
        situacao = SituacaoEquipamento.EM_MANUTENCAO;
    }

    public void retornarDaManutencao() throws CampusLabException {
        if (situacao != SituacaoEquipamento.EM_MANUTENCAO) {
            throw new CampusLabException("Equipamento nao esta em manutencao!");
        }
        situacao = SituacaoEquipamento.DISPONIVEL;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public SituacaoEquipamento getSituacao() {
        return situacao;
    }

    @Override
    public String toString() {
        return patrimonio + " - " + nome + " | " + categoria + " | " + descricao + " | " + situacao;
    }
}
