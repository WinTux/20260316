package com.pepe.monolitico.Controllers;

import com.pepe.monolitico.Models.Orden;
import com.pepe.monolitico.Services.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ordenes")
public class OrdenController {
    @Autowired
    private OrdenService ordenService;
    @PostMapping
    public Orden crear(@RequestBody Orden orden){
        return ordenService.registrarOrden(orden);
    }
    @GetMapping
    public List<Orden> getTodos(){
        return ordenService.listarOrdenes();
    }
}