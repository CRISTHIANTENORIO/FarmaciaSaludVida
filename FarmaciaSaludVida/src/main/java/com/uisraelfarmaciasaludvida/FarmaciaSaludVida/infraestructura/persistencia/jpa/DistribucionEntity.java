package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "distribucion")
public class DistribucionEntity {
	
	@Id
	private int idVehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private double capacidadCarga;
    private String estado;

}
