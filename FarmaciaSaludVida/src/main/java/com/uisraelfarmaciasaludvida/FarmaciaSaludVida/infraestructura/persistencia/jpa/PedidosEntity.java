package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa;




import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class PedidosEntity {

	@Id
	    private int idPedido;
	    private Date fechaPedido;
	    private double subtotal;
	    private double iva;
	    private double total;
}
