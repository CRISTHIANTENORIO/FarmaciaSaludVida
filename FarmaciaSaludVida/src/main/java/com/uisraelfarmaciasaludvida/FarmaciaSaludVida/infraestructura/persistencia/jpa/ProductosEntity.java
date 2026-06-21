package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;



import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "productos")

public class ProductosEntity {
	
	@Id
	private int idProducto;
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precioCompra;
    private double precioVenta;
    private Date fechaCaducidad;
    private String presentacion;
    private boolean estado;

}
