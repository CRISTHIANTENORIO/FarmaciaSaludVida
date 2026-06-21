package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.dominio.entidades;

public class Inventarios {
	
	private int idInventarios;
    private int stockActual;
    private int stockMinimo;
    private int stockMaximo;
    private String ubicacion;
    private String observacion;
    
    
	public int getIdInventarios() {
		return idInventarios;
	}
	public void setIdInventarios(int idInventarios) {
		this.idInventarios = idInventarios;
	}
	public int getStockActual() {
		return stockActual;
	}
	public void setStockActual(int stockActual) {
		this.stockActual = stockActual;
	}
	public int getStockMinimo() {
		return stockMinimo;
	}
	public void setStockMinimo(int stockMinimo) {
		this.stockMinimo = stockMinimo;
	}
	public int getStockMaximo() {
		return stockMaximo;
	}
	public void setStockMaximo(int stockMaximo) {
		this.stockMaximo = stockMaximo;
	}
	public String getUbicacion() {
		return ubicacion;
	}
	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public Inventarios() {
		
	}

}
