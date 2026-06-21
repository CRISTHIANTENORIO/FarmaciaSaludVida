package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "proveedores")

public class ProveedoresEntity {

	
@Id
	private int idProveedor;
    private String ruc;
    private String nombre;
    private String representante;
    private String telefono;
    private String correo;
    private String direccion;
    private boolean estado;
}
