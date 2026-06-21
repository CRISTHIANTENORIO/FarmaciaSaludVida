package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "inventarios")

public class InventariosEntity {

	@Id
	private int idInventarios;
    private int stockActual;
    private int stockMinimo;
    private int stockMaximo;
    private String ubicacion;
    private String observacion;
}
