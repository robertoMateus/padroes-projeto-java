package one.digital.innovation.gof.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import one.digital.innovation.gof.model.Cliente;
import one.digital.innovation.gof.model.ClienteRepository;
import one.digital.innovation.gof.model.Endereco;
import one.digital.innovation.gof.model.EnderecoRepository;
import one.digital.innovation.gof.service.ClienteService;
import one.digital.innovation.gof.service.ViaCepService;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    @Override
    public void inserir(Cliente cliente) {
        salvarClienteComCep(cliente);
    }

    
    @Override
    public void atualizar(Cliente cliente) {
        Optional<Cliente> clienteExistente = clienteRepository.findById(cliente.getId());
        if (clienteExistente.isPresent()) {
            salvarClienteComCep(cliente);
        } else {
            throw new RuntimeException("Cliente não encontrado para atualização");
        }

    }

    @Override
    public void deletar(String id) {
        clienteRepository.deleteById(id);
    }
    
    private void salvarClienteComCep(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            return enderecoRepository.save(novoEndereco);
        });
        cliente.setEndereco(endereco);
        clienteRepository.save(cliente);
    }
}
