package com.pauloeduardoog.minicrm.repository;

import com.pauloeduardoog.minicrm.model.Cliente;
import com.pauloeduardoog.minicrm.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository  extends JpaRepository <Contato, Long > {
}
