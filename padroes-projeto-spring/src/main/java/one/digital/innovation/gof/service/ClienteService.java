package one.digital.innovation.gof.service;

import one.digital.innovation.gof.model.Cliente;

public interface ClienteService {
    Iterable<Cliente> buscarTodos();
    
    Cliente buscarPorId(String id);

    void inserir(Cliente cliente);

    void atualizar(Cliente cliente);

    void deletar(String id);
}
