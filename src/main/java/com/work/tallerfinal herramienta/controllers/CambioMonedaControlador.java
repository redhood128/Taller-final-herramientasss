package com.taller.apicambiomoneda.controladores;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.taller.apicambiomoneda.entidades.CambioMoneda;
import com.taller.apicambiomoneda.interfaces.ICambioMonedaServicio;

@RestController
@RequestMapping("/cambios")
public class CambioMonedaControlador {
    private ICambioMonedaServicio servicio;
    public CambioMonedaControlador(ICambioMonedaServicio servicio) {
        this.servicio = servicio;
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public ResponseEntity<List<CambioMoneda>> listar() {
        List<CambioMoneda> cambios = servicio.listar();
        return new ResponseEntity<>(cambios, HttpStatus.OK);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/obtener/{id}", method = RequestMethod.GET)
    public ResponseEntity<CambioMoneda> obtenerPorId(@PathVariable Long id) {
        CambioMoneda cambio = servicio.obtenerPorId(id);
        if (cambio != null) {
            return new ResponseEntity<>(cambio, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public ResponseEntity<CambioMoneda> agregar(@RequestBody CambioMoneda cambioMoneda) {
        CambioMoneda nuevoCambio = servicio.guardar(cambioMoneda);
        return new ResponseEntity<>(nuevoCambio, HttpStatus.CREATED);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/actualizar/{id}", method = RequestMethod.PUT)
    public ResponseEntity<CambioMoneda> actualizar(@PathVariable Long id, @RequestBody CambioMoneda cambioMoneda) {
        CambioMoneda cambioActualizado = servicio.actualizar(id, cambioMoneda);
        if (cambioActualizado != null) {
            return new ResponseEntity<>(cambioActualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        CambioMoneda cambio = servicio.obtenerPorId(id);
        if (cambio != null) {
            servicio.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/consultar", method = RequestMethod.GET)
    public ResponseEntity<List<CambioMoneda>> consultarPorRangoFechas(@RequestParam Long idMoneda, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        List<CambioMoneda> cambios = servicio.obtenerPorRangoFechas(idMoneda, fechaInicio, fechaFin);
        return new ResponseEntity<>(cambios, HttpStatus.OK);
    }
}
