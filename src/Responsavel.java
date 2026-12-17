// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

public class Responsavel extends Usuario {

    public Responsavel(String matricula, String nome, String email) {
        super(matricula, nome, email, true);
    }

    @Override
    public String getPerfil() {
        return "Responsavel pelo laboratorio";
    }
}
