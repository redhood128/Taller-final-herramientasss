package com.taller.apicambiomoneda.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.taller.apicambiomoneda.entidades.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Long> {}
