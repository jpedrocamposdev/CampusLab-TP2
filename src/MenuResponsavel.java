// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.util.List;
import java.util.Scanner;

public class MenuResponsavel extends Menu {

    public MenuResponsavel(CampusLab sistema, Scanner entrada) {
        super(sistema, entrada);
    }

    @Override
    protected void mostrarOpcoes() {
        System.out.println("\n=== MENU DO RESPONSAVEL ===");
        System.out.println("1 - Consultar equipamentos");
        System.out.println("2 - Analisar solicitacoes");
        System.out.println("3 - Registrar devolucao");
        System.out.println("4 - Cadastrar equipamento");
        System.out.println("5 - Enviar para manutencao");
        System.out.println("6 - Retornar da manutencao");
        System.out.println("7 - Ver todas as movimentacoes");
    }

    @Override
    protected void executarOpcao(int opcao) throws CampusLabException {

        switch (opcao) {

            case 1:
                mostrarEquipamentos();
                break;

            case 2:
                analisar();
                break;

            case 3:
                List<Emprestimo> ativos = sistema.listarPorSituacao(SituacaoEmprestimo.ATIVO);
                mostrarEmprestimos(ativos);

                if (!ativos.isEmpty()) {
                    int id = lerNumero("Numero do emprestimo: ");
                    sistema.devolver(id);
                    System.out.println("Devolucao registrada!");
                }
                break;

            case 4:
                String patrimonio = lerTexto("Patrimonio: ");
                String nome = lerTexto("Nome: ");
                String descricao = lerTexto("Descricao: ");
                String categoria = lerTexto("Categoria: ");

                sistema.cadastrarEquipamento(patrimonio, nome, descricao, categoria);
                System.out.println("Equipamento cadastrado!");
                break;

            case 5:
                String codigo = lerTexto("Patrimonio: ");
                Equipamento equipamento = sistema.buscarEquipamento(codigo);
                equipamento.enviarParaManutencao();
                System.out.println("Equipamento em manutencao!");
                break;

            case 6:
                String codigoRetorno = lerTexto("Patrimonio: ");
                Equipamento retorno = sistema.buscarEquipamento(codigoRetorno);
                retorno.retornarDaManutencao();
                System.out.println("Equipamento disponivel!");
                break;

            case 7:
                mostrarEmprestimos(sistema.listarTodos());
                break;

            default:
                System.out.println("Opcao invalida!");
        }
    }

    private void analisar() throws CampusLabException {

        List<Emprestimo> pendentes = sistema.listarPorSituacao(SituacaoEmprestimo.AGUARDANDO_ANALISE);
        mostrarEmprestimos(pendentes);

        if (pendentes.isEmpty()) {
            return;
        }

        int id = lerNumero("Numero da solicitacao: ");

        System.out.println("1 - Autorizar e registrar retirada");
        System.out.println("2 - Rejeitar");
        int decisao = lerNumero("Escolha uma opcao: ");

        if (decisao == 1) {
            sistema.autorizar(id);
            System.out.println("Retirada registrada! Prazo de " + Emprestimo.PRAZO_DIAS + " dias.");

        } else if (decisao == 2) {
            sistema.rejeitar(id);
            System.out.println("Solicitacao rejeitada!");

        } else {
            System.out.println("Opcao invalida!");
        }
    }
}
