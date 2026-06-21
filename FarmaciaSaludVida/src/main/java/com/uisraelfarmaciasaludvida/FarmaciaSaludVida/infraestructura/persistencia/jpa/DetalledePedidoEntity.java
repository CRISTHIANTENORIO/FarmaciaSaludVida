package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "detalledepedido")
public class DetalledePedidoEntity {

	@Id
	private int idDetalle;
    private int cantidad;
    private double precioUnitario;
    private double descuento;
    private double subtotal;
}
