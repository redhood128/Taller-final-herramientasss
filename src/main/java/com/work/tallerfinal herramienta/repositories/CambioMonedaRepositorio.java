package com.taller.apicambiomoneda.repositorios;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.taller.apicambiomoneda.entidades.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Long> {
    @Query("SELECT c FROM CambioMoneda c WHERE c.moneda.id = :idMoneda AND c.fecha BETWEEN :fechaInicio AND :fechaFin ORDER BY c.fecha")
    List<CambioMoneda> findByMonedaAndFechaBetween(@Param("idMoneda") Long idMoneda, @Param("fechaInicio") LocalDate fechaInicio, @Param("fechaFin") LocalDate fechaFin);
}
