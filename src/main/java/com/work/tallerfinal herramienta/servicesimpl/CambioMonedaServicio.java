package com.taller.apicambiomoneda.servicios;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.taller.apicambiomoneda.entidades.CambioMoneda;
import com.taller.apicambiomoneda.interfaces.ICambioMonedaServicio;
import com.taller.apicambiomoneda.repositorios.CambioMonedaRepositorio;

@Service
public class CambioMonedaServicio implements ICambioMonedaServicio {
    private CambioMonedaRepositorio repositorio;
    public CambioMonedaServicio(CambioMonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }
    @Override
    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }
    @Override
    public CambioMoneda obtenerPorId(Long id) {
        var cambioBuscado = repositorio.findById(id);
        if (cambioBuscado.isPresent()) {
            return cambioBuscado.get();
        }
        return null;
    }
    @Override
    public CambioMoneda guardar(CambioMoneda cambioMoneda) {
        return repositorio.save(cambioMoneda);
    }
    @Override
    public CambioMoneda actualizar(Long id, CambioMoneda cambioMoneda) {
        var cambioExistente = repositorio.findById(id);
        if (cambioExistente.isPresent()) {
            CambioMoneda cambioActualizar = cambioExistente.get();
            cambioActualizar.setMoneda(cambioMoneda.getMoneda());
            cambioActualizar.setFecha(cambioMoneda.getFecha());
            cambioActualizar.setValor(cambioMoneda.getValor());
            return repositorio.save(cambioActualizar);
        }
        return null;
    }
    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
    @Override
    public List<CambioMoneda> obtenerPorRangoFechas(Long idMoneda, LocalDate fechaInicio, LocalDate fechaFin) {
        return repositorio.findByMonedaAndFechaBetween(idMoneda, fechaInicio, fechaFin);
    }
}
