// João Pedro Vidal de Campos - Projeto de Bloco: Desenvolvimento Back-End [26E4_5] - TP2

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CampusLab implements Serializable {

    public static final int LIMITE_EMPRESTIMOS = 2;
    private static final String ARQUIVO = "campuslab.dat";

    private Map<String, Usuario> usuarios = new HashMap<>();
    private Map<String, Equipamento> equipamentos = new LinkedHashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public Usuario entrar(String matricula) throws CampusLabException {
        Usuario usuario = usuarios.get(matricula.trim().toUpperCase());

        if (usuario == null) {
            throw new CampusLabException("Matricula nao encontrada!");
        }

        return usuario;
    }

    public List<Equipamento> listarEquipamentos() {
        return new ArrayList<>(equipamentos.values());
    }

    public Equipamento buscarEquipamento(String patrimonio) throws CampusLabException {
        Equipamento equipamento = equipamentos.get(patrimonio.trim().toUpperCase());

        if (equipamento == null) {
            throw new CampusLabException("Equipamento nao encontrado!");
        }

        return equipamento;
    }

    public Emprestimo buscarEmprestimo(int id) throws CampusLabException {

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == id) {
                return emprestimo;
            }
        }

        throw new CampusLabException("Emprestimo nao encontrado!");
    }

    public Emprestimo solicitar(Solicitante solicitante, String patrimonio) throws CampusLabException {

        if (!solicitante.isAtivo()) {
            throw new CampusLabException("Usuario inativo!");
        }

        int solicitacoes = 0;

        for (Emprestimo emprestimo : listarDoSolicitante(solicitante)) {
            if (emprestimo.estaAtrasado(LocalDate.now())) {
                throw new CampusLabException("Voce possui emprestimos atrasados!");
            }

            if (emprestimo.estaEmAberto()) {
                solicitacoes++;
            }
        }

        if (solicitacoes >= LIMITE_EMPRESTIMOS) {
            throw new CampusLabException("Limite de dois emprestimos atingido!");
        }

        Equipamento equipamento = buscarEquipamento(patrimonio);

        if (!equipamento.estaDisponivel()) {
            throw new CampusLabException("Equipamento indisponivel!");
        }

        Emprestimo emprestimo = new Emprestimo(emprestimos.size() + 1, solicitante, equipamento);
        emprestimos.add(emprestimo);

        return emprestimo;
    }

    public void cancelar(Solicitante solicitante, int id) throws CampusLabException {
        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo.getSolicitante() != solicitante) {
            throw new CampusLabException("Essa solicitacao pertence a outro usuario!");
        }

        emprestimo.cancelar();
    }

    public void autorizar(int id) throws CampusLabException {
        Emprestimo emprestimo = buscarEmprestimo(id);
        emprestimo.autorizar(LocalDate.now());
    }

    public void rejeitar(int id) throws CampusLabException {
        Emprestimo emprestimo = buscarEmprestimo(id);
        emprestimo.rejeitar();
    }

    public void devolver(int id) throws CampusLabException {
        Emprestimo emprestimo = buscarEmprestimo(id);
        emprestimo.devolver(LocalDate.now());
    }

    public void cadastrarEquipamento(String patrimonio, String nome, String descricao, String categoria)
            throws CampusLabException {

        patrimonio = patrimonio.trim().toUpperCase();

        if (patrimonio.isBlank() || nome.isBlank() || descricao.isBlank() || categoria.isBlank()) {
            throw new CampusLabException("Preencha todos os dados do equipamento!");
        }

        if (equipamentos.containsKey(patrimonio)) {
            throw new CampusLabException("Patrimonio ja cadastrado!");
        }

        Equipamento equipamento = new Equipamento(patrimonio, nome, descricao, categoria);
        equipamentos.put(patrimonio, equipamento);
    }

    public List<Emprestimo> listarDoSolicitante(Solicitante solicitante) {

        List<Emprestimo> lista = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getSolicitante() == solicitante) {
                lista.add(emprestimo);
            }
        }

        return lista;
    }

    public List<Emprestimo> listarPorSituacao(SituacaoEmprestimo situacao) {

        List<Emprestimo> lista = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getSituacao() == situacao) {
                lista.add(emprestimo);
            }
        }

        return lista;
    }

    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(emprestimos);
    }

    public void adicionarUsuario(Usuario usuario) throws CampusLabException {

        String matricula = usuario.getMatricula().trim().toUpperCase();

        if (matricula.isBlank()) {
            throw new CampusLabException("Matricula invalida!");
        }

        if (usuarios.containsKey(matricula)) {
            throw new CampusLabException("Matricula ja cadastrada!");
        }

        usuarios.put(matricula, usuario);
    }

    public void salvar() throws CampusLabException {

        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            saida.writeObject(this);
        } catch (IOException e) {
            throw new CampusLabException("Erro ao salvar os dados!");
        }
    }

    public static CampusLab carregar() throws CampusLabException {

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (CampusLab) entrada.readObject();

        } catch (FileNotFoundException e) {
            return criarComDadosIniciais();

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new CampusLabException("Erro ao ler os dados!");
        }
    }

    private static CampusLab criarComDadosIniciais() throws CampusLabException {

        CampusLab sistema = new CampusLab();

        sistema.adicionarUsuario(new Responsavel("F001", "Marta Ribeiro", "marta@campus.edu.br"));
        sistema.adicionarUsuario(new Solicitante("A001", "Joao Pedro", "joao@campus.edu.br", true, "Aluno"));
        sistema.adicionarUsuario(new Solicitante("A002", "Ana Souza", "ana@campus.edu.br", true, "Aluno"));
        sistema.adicionarUsuario(new Solicitante("P001", "Carlos Lima", "carlos@campus.edu.br", true, "Professor"));
        sistema.adicionarUsuario(new Solicitante("A003", "Pedro Alves", "pedro@campus.edu.br", false, "Aluno"));

        sistema.cadastrarEquipamento("NB-001", "Notebook Dell", "i5, 16 GB", "Notebook");
        sistema.cadastrarEquipamento("NB-002", "Notebook Dell", "i5, 16 GB", "Notebook");
        sistema.cadastrarEquipamento("PJ-001", "Projetor Epson", "HDMI", "Projetor");
        sistema.cadastrarEquipamento("CM-001", "Camera Canon", "Lente 18-45 mm", "Camera");
        sistema.cadastrarEquipamento("MC-001", "Microfone Rode", "Sem fio", "Microfone");

        Solicitante ana = (Solicitante) sistema.entrar("A002");
        Equipamento notebook = sistema.buscarEquipamento("NB-002");
        LocalDateTime data = LocalDateTime.now().minusDays(10);

        Emprestimo atrasado = new Emprestimo(1, ana, notebook, data);
        atrasado.autorizar(data.toLocalDate());
        sistema.emprestimos.add(atrasado);

        sistema.salvar();

        return sistema;
    }
}
