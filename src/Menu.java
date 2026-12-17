// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.util.List;
import java.util.Scanner;

public abstract class Menu {

    protected CampusLab sistema;
    protected Scanner entrada;

    public Menu(CampusLab sistema, Scanner entrada) {
        this.sistema = sistema;
        this.entrada = entrada;
    }

    protected abstract void mostrarOpcoes();

    protected abstract void executarOpcao(int opcao) throws CampusLabException;

    public void executar() {

        int opcao = -1;

        while (opcao != 0) {
            mostrarOpcoes();
            System.out.println("0 - Voltar");
            opcao = lerNumero("Escolha uma opcao: ");

            if (opcao != 0) {
                try {
                    executarOpcao(opcao);
                    sistema.salvar();
                } catch (CampusLabException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    protected int lerNumero(String pergunta) {

        while (true) {
            System.out.print(pergunta);

            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }
    }

    protected String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return entrada.nextLine().trim();
    }

    protected void mostrarEquipamentos() {
        List<Equipamento> equipamentos = sistema.listarEquipamentos();

        System.out.println("\nEQUIPAMENTOS:");

        if (equipamentos.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado!");
        } else {
            for (Equipamento equipamento : equipamentos) {
                System.out.println(equipamento);
            }
        }
    }

    protected void mostrarEmprestimos(List<Emprestimo> lista) {

        if (lista.isEmpty()) {
            System.out.println("Nenhum emprestimo encontrado!");
        } else {
            for (Emprestimo emprestimo : lista) {
                System.out.println(emprestimo);
            }
        }
    }
}
