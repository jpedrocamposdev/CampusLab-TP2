// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.util.Scanner;

public class MenuSolicitante extends Menu {

    private Solicitante solicitante;

    public MenuSolicitante(CampusLab sistema, Scanner entrada, Solicitante solicitante) {
        super(sistema, entrada);
        this.solicitante = solicitante;
    }

    @Override
    protected void mostrarOpcoes() {
        System.out.println("\n=== MENU DO SOLICITANTE ===");
        System.out.println("1 - Consultar equipamentos");
        System.out.println("2 - Solicitar emprestimo");
        System.out.println("3 - Cancelar solicitacao");
        System.out.println("4 - Meus emprestimos");
    }

    @Override
    protected void executarOpcao(int opcao) throws CampusLabException {

        switch (opcao) {

            case 1:
                mostrarEquipamentos();
                break;

            case 2:
                mostrarEquipamentos();
                String patrimonio = lerTexto("Patrimonio do equipamento: ");
                Emprestimo emprestimo = sistema.solicitar(solicitante, patrimonio);
                System.out.println("Solicitacao " + emprestimo.getId() + " registrada! Aguardando analise.");
                break;

            case 3:
                mostrarEmprestimos(sistema.listarDoSolicitante(solicitante));
                int id = lerNumero("Numero da solicitacao: ");
                sistema.cancelar(solicitante, id);
                System.out.println("Solicitacao cancelada!");
                break;

            case 4:
                mostrarEmprestimos(sistema.listarDoSolicitante(solicitante));
                break;

            default:
                System.out.println("Opcao invalida!");
        }
    }
}
