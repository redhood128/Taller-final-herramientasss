package com.taller.apicambiomoneda.interfaces;

import java.time.LocalDate;
import java.util.List;
import com.taller.apicambiomoneda.entidades.CambioMoneda;

public interface ICambioMonedaServicio {
    public List<CambioMoneda> listar();
    public CambioMoneda obtenerPorId(Long id);
    public CambioMoneda guardar(CambioMoneda cambioMoneda);
    public CambioMoneda actualizar(Long id, CambioMoneda cambioMoneda);
    public void eliminar(Long id);
    public List<CambioMoneda> obtenerPorRangoFechas(Long idMoneda, LocalDate fechaInicio, LocalDate fechaFin);
}
