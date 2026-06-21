package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.dominio.entidades;

public class Farmacias {

	private int idFarmacias;
    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;
    private String horario;
    private boolean estado;
    
    
	public int getIdFarmacias() {
		return idFarmacias;
	}
	public void setIdFarmacias(int idFarmacias) {
		this.idFarmacias = idFarmacias;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getHorario() {
		return horario;
	}
	public void setHorario(String horario) {
		this.horario = horario;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public Farmacias() {
	
	}
}
