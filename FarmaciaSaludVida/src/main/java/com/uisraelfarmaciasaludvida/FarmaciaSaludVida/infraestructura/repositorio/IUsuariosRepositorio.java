package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.UsuariosEntity;

public interface IUsuariosRepositorio extends JpaRepository<UsuariosEntity, Integer>{
		
}
