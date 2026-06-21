package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.dominio.entidades;

import java.sql.Date;

public class Pedidos {
	
	    private int idPedido;
	    private Date fechaPedido;
	    private double subtotal;
	    private double iva;
	    private double total;
	    
	    
		public int getIdPedido() {
			return idPedido;
		}
		public void setIdPedido(int idPedido) {
			this.idPedido = idPedido;
		}
		public Date getFechaPedido() {
			return fechaPedido;
		}
		public void setFechaPedido(Date fechaPedido) {
			this.fechaPedido = fechaPedido;
		}
		public double getSubtotal() {
			return subtotal;
		}
		public void setSubtotal(double subtotal) {
			this.subtotal = subtotal;
		}
		public double getIva() {
			return iva;
		}
		public void setIva(double iva) {
			this.iva = iva;
		}
		public double getTotal() {
			return total;
		}
		public void setTotal(double total) {
			this.total = total;
		}
		public Pedidos() {
			super();
		}
	
		
	    

}
