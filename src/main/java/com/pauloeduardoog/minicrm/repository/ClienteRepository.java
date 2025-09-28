package com.pauloeduardoog.minicrm.repository;

import com.pauloeduardoog.minicrm.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository  extends JpaRepository <Cliente, Long > {
}
