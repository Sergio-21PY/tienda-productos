package cl.duoc.ser.sotoc.tiendaproductos.controller;

import cl.duoc.ser.sotoc.tiendaproductos.model.Producto;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/productos") //Ruta de acceso a la API
public class ProductoController {

    private List<Producto> listaProductos = new ArrayList<>();

    //Productos ya en lista.
    public ProductoController(){
        listaProductos.add(new Producto(1,"Papas",5000));
        listaProductos.add(new Producto(2,"Bebida",10000));

    }
    //Obtencion de productos de la lista.
    @GetMapping
    public List<Producto> obtenerProductos(){
        return listaProductos;
    }

    //Creacion de productos.
    @PostMapping
    public String crearProducto(@RequestBody Producto nuevoProducto){
        listaProductos.add(nuevoProducto);
        return "Producto creado exitosamente";
    }





}
