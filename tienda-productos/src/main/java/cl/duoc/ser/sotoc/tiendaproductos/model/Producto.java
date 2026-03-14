package cl.duoc.ser.sotoc.tiendaproductos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Producto {

    private int id;
    private String nombre;
    private int valor;
}
