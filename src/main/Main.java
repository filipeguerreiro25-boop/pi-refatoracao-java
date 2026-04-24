package main;

import model.Cliente;
import service.ClienteService;

public class Main {

    public static void main(String[] args) {

        ClienteService service = new ClienteService();

        try {
            Cliente cliente = new Cliente("12345678900", "Filipe", "11999999999", "teste@gmail.com");

            service.cadastrarCliente(cliente);

            System.out.println(service.listarClientes());

            service.excluirCliente("12345678900");

            System.out.println("Teste finalizado com sucesso!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}