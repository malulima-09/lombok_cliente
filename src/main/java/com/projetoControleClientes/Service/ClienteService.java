package com.projetoControleClientes.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoControleClientes.Entity.Cliente;
import com.projetoControleClientes.Repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository repository;

	public ClienteService(ClienteRepository repository) {
		this.repository = repository;
	}

	public Cliente salvar(Cliente cliente) {
		return repository.save(cliente);
	}

	public List<Cliente> listarTodos() {
		return repository.findAll();
	}

	public Optional<Cliente> buscarPorId(Long id) {
		return repository.findById(id);
	}

	public Cliente atualizar(Long id, Cliente cliente) {
		cliente.setId(id);
		return repository.save(cliente);
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
