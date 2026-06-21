package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class UsuariosEntity {

	
	@Id
	private int idUsuario;
    private String nombres;
    private String apellidos;
    private String cedula;
    private String correo;
    private String password;
    private String telefono;
    private boolean estado;
}
