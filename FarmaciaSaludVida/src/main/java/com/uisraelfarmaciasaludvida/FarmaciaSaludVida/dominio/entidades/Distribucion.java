package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.dominio.entidades;

public class Distribucion {
	
	
	    private int idVehiculo;
	    private String placa;
	    private String marca;
	    private String modelo;
	    private double capacidadCarga;
	    private String estado;
	    
	    
		public int getIdVehiculo() {
			return idVehiculo;
		}
		public void setIdVehiculo(int idVehiculo) {
			this.idVehiculo = idVehiculo;
		}
		public String getPlaca() {
			return placa;
		}
		public void setPlaca(String placa) {
			this.placa = placa;
		}
		public String getMarca() {
			return marca;
		}
		public void setMarca(String marca) {
			this.marca = marca;
		}
		public String getModelo() {
			return modelo;
		}
		public void setModelo(String modelo) {
			this.modelo = modelo;
		}
		public double getCapacidadCarga() {
			return capacidadCarga;
		}
		public void setCapacidadCarga(double capacidadCarga) {
			this.capacidadCarga = capacidadCarga;
		}
		public String getEstado() {
			return estado;
		}
		public void setEstado(String estado) {
			this.estado = estado;
		}
		public Distribucion() {
			
		}
	    
	    

}
