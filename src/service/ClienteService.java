package service;

import model.Cliente;
import repository.ClienteDAO;

import java.util.List;

public class ClienteService {

    private ClienteDAO clienteDAO = new ClienteDAO();

    // ✅ Cadastrar cliente
    public void cadastrarCliente(Cliente cliente) {

        validarCliente(cliente);

        try {
            clienteDAO.salvar(cliente);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar cliente.");
        }
    }

    // ✅ Listar clientes
    public List<Cliente> listarClientes() {
        try {
            return clienteDAO.listarTodos();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar clientes.");
        }
    }

    // ✅ Excluir cliente
    public void excluirCliente(String cpf) {

        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF inválido.");
        }

        try {
            clienteDAO.excluir(cpf);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir cliente.");
        }
    }

    // 🔒 Validações (regra de negócio)
    private void validarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }

        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório.");
        }

        if (cliente.getNome() == null || cliente.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().isEmpty()) {
            throw new IllegalArgumentException("Telefone é obrigatório.");
        }

        if (cliente.getEmail() == null || cliente.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email é obrigatório.");
        }
    }
}