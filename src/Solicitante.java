// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

public class Solicitante extends Usuario {

    private String tipo;

    public Solicitante(String matricula, String nome, String email, boolean ativo, String tipo) {
        super(matricula, nome, email, ativo);
        this.tipo = tipo;
    }

    @Override
    public String getPerfil() {
        return "Solicitante (" + tipo + ")";
    }

    public String getTipo() {
        return tipo;
    }
}
