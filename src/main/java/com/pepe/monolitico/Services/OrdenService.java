package com.pepe.monolitico.Services;

import com.pepe.monolitico.Models.Orden;
import com.pepe.monolitico.Models.Producto;
import com.pepe.monolitico.Repositories.OrdenRepository;
import com.pepe.monolitico.Repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdenService {
    @Autowired
    private OrdenRepository ordenRepository;
    @Autowired
    private ProductoRepository productoRepository;
    public Orden registrarOrden(Orden orden){
        Producto producto = productoRepository.findById(orden.getProductoId())
                .orElseThrow(()->new RuntimeException("Producto no encontrado"));
        orden.setPrecioTotal(producto.getPrecio() * orden.getCantidad());
        return ordenRepository.save(orden);
    }
    public List<Orden> listarOrdenes(){
        return ordenRepository.findAll();
    }
}
