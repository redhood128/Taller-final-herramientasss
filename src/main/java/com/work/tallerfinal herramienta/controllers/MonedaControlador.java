package com.taller.apicambiomoneda.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.taller.apicambiomoneda.entidades.Moneda;
import com.taller.apicambiomoneda.interfaces.IMonedaServicio;

@RestController
@RequestMapping("/monedas")
public class MonedaControlador {
    private IMonedaServicio servicio;
    public MonedaControlador(IMonedaServicio servicio) {
        this.servicio = servicio;
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public ResponseEntity<List<Moneda>> listar() {
        List<Moneda> monedas = servicio.listar();
        return new ResponseEntity<>(monedas, HttpStatus.OK);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/obtener/{id}", method = RequestMethod.GET)
    public ResponseEntity<Moneda> obtenerPorId(@PathVariable Long id) {
        Moneda moneda = servicio.obtenerPorId(id);
        if (moneda != null) {
            return new ResponseEntity<>(moneda, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public ResponseEntity<Moneda> agregar(@RequestBody Moneda moneda) {
        Moneda nuevaMoneda = servicio.guardar(moneda);
        return new ResponseEntity<>(nuevaMoneda, HttpStatus.CREATED);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/actualizar/{id}", method = RequestMethod.PUT)
    public ResponseEntity<Moneda> actualizar(@PathVariable Long id, @RequestBody Moneda moneda) {
        Moneda monedaActualizada = servicio.actualizar(id, moneda);
        if (monedaActualizada != null) {
            return new ResponseEntity<>(monedaActualizada, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @CrossOrigin(origins = "http://localhost:4200")
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Moneda moneda = servicio.obtenerPorId(id);
        if (moneda != null) {
            servicio.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
