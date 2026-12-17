// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Emprestimo implements Serializable {

    public static final int PRAZO_DIAS = 7;

    private int id;
    private Solicitante solicitante;
    private Equipamento equipamento;
    private LocalDateTime dataSolicitacao;
    private LocalDate dataRetirada;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private SituacaoEmprestimo situacao;

    public Emprestimo(int id, Solicitante solicitante, Equipamento equipamento) throws CampusLabException {
        this(id, solicitante, equipamento, LocalDateTime.now());
    }

    public Emprestimo(int id, Solicitante solicitante, Equipamento equipamento, LocalDateTime dataSolicitacao)
            throws CampusLabException {
        equipamento.reservar();
        this.id = id;
        this.solicitante = solicitante;
        this.equipamento = equipamento;
        this.dataSolicitacao = dataSolicitacao;
        this.situacao = SituacaoEmprestimo.AGUARDANDO_ANALISE;
    }

    public void autorizar(LocalDate hoje) throws CampusLabException {

        if (situacao != SituacaoEmprestimo.AGUARDANDO_ANALISE) {
            throw new CampusLabException("A solicitacao nao esta aguardando analise!");
        }

        equipamento.emprestar();
        dataRetirada = hoje;
        dataPrevistaDevolucao = hoje.plusDays(PRAZO_DIAS);
        situacao = SituacaoEmprestimo.ATIVO;
    }

    public void rejeitar() throws CampusLabException {

        if (situacao != SituacaoEmprestimo.AGUARDANDO_ANALISE) {
            throw new CampusLabException("A solicitacao nao esta aguardando analise!");
        }

        equipamento.liberar();
        situacao = SituacaoEmprestimo.REJEITADO;
    }

    public void cancelar() throws CampusLabException {

        if (situacao != SituacaoEmprestimo.AGUARDANDO_ANALISE) {
            throw new CampusLabException("Nao e possivel cancelar essa solicitacao!");
        }

        equipamento.liberar();
        situacao = SituacaoEmprestimo.CANCELADO;
    }

    public void devolver(LocalDate hoje) throws CampusLabException {

        if (situacao != SituacaoEmprestimo.ATIVO) {
            throw new CampusLabException("Emprestimo nao esta ativo!");
        }

        equipamento.liberar();
        dataDevolucao = hoje;
        situacao = SituacaoEmprestimo.FINALIZADO;
    }

    public boolean estaAtrasado(LocalDate hoje) {
        return situacao == SituacaoEmprestimo.ATIVO && hoje.isAfter(dataPrevistaDevolucao);
    }

    public boolean estaEmAberto() {
        return situacao == SituacaoEmprestimo.AGUARDANDO_ANALISE || situacao == SituacaoEmprestimo.ATIVO;
    }

    public int getId() {
        return id;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public LocalDateTime getDataSolicitacao() {
        return dataSolicitacao;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public SituacaoEmprestimo getSituacao() {
        return situacao;
    }

    @Override
    public String toString() {
        String texto = id + " - " + equipamento.getNome() + " (" + equipamento.getPatrimonio() + ")"
                + " | " + solicitante.getNome() + " | " + situacao;

        texto += " | Pedido: " + dataSolicitacao.toLocalDate();

        if (estaAtrasado(LocalDate.now())) {
            texto += " (ATRASADO)";
        }

        if (dataRetirada != null) {
            texto += " | Retirada: " + dataRetirada + " | Prazo: " + dataPrevistaDevolucao;
        }

        if (dataDevolucao != null) {
            texto += " | Devolucao: " + dataDevolucao;
        }

        return texto;
    }
}
