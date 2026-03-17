package com.projetoControleClientes.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoControleClientes.Entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
