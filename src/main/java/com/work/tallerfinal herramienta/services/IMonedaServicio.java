package com.taller.apicambiomoneda.interfaces;

import java.util.List;
import com.taller.apicambiomoneda.entidades.Moneda;

public interface IMonedaServicio {
    public List<Moneda> listar();
    public Moneda obtenerPorId(Long id);
    public Moneda guardar(Moneda moneda);
    public Moneda actualizar(Long id, Moneda moneda);
    public void eliminar(Long id);
}
