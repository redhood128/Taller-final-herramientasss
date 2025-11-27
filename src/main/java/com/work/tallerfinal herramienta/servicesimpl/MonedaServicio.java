package com.taller.apicambiomoneda.servicios;

import java.util.List;
import org.springframework.stereotype.Service;
import com.taller.apicambiomoneda.entidades.Moneda;
import com.taller.apicambiomoneda.interfaces.IMonedaServicio;
import com.taller.apicambiomoneda.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio implements IMonedaServicio {
    private MonedaRepositorio repositorio;
    public MonedaServicio(MonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }
    @Override
    public List<Moneda> listar() {
        return repositorio.findAll();
    }
    @Override
    public Moneda obtenerPorId(Long id) {
        var monedaBuscada = repositorio.findById(id);
        if (monedaBuscada.isPresent()) {
            return monedaBuscada.get();
        }
        return null;
    }
    @Override
    public Moneda guardar(Moneda moneda) {
        return repositorio.save(moneda);
    }
    @Override
    public Moneda actualizar(Long id, Moneda moneda) {
        var monedaExistente = repositorio.findById(id);
        if (monedaExistente.isPresent()) {
            Moneda monedaActualizar = monedaExistente.get();
            monedaActualizar.setNombre(moneda.getNombre());
            monedaActualizar.setSimbolo(moneda.getSimbolo());
            return repositorio.save(monedaActualizar);
        }
        return null;
    }
    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
