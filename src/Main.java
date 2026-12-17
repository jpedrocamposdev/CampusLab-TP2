// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        CampusLab sistema;

        try {
            sistema = CampusLab.carregar();
        } catch (CampusLabException e) {
            System.out.println(e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        String matricula = "";

        try {
            while (!matricula.equals("0")) {

                System.out.println("\n=== CAMPUSLAB ===");
                System.out.print("Digite a matricula (0 para sair): ");
                matricula = scanner.nextLine().trim();

                if (!matricula.equals("0")) {
                    try {
                        Usuario usuario = sistema.entrar(matricula);
                        System.out.println("Bem-vindo, " + usuario);

                        Menu menu;

                        if (usuario instanceof Solicitante) {
                            menu = new MenuSolicitante(sistema, scanner, (Solicitante) usuario);
                        } else {
                            menu = new MenuResponsavel(sistema, scanner);
                        }

                        menu.executar();

                    } catch (CampusLabException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }

        } catch (NoSuchElementException e) {
            System.out.println("Entrada encerrada!");
        } finally {
            scanner.close();
        }

        System.out.println("Encerrando o CampusLab...");
    }
}
