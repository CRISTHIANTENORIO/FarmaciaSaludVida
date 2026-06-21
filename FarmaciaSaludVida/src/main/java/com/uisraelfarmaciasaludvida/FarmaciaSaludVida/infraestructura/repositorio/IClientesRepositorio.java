package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.ClientesEntity;

public interface IClientesRepositorio extends JpaRepository<ClientesEntity, Integer>{
	
}


