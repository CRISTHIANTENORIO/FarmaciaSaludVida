package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "clientes")


public class ClientesEntity {

	@Id
	    private int idCliente;
	    private String cedulaRuc;
	    private String nombres;
	    private String apellidos;
	    private String direccion;
	    private String telefono;
	    private String correo;
	    private boolean estado;
}
