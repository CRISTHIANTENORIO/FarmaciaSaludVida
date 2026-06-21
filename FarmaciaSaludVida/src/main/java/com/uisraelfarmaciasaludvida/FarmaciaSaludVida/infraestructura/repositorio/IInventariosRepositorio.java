package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.InventariosEntity;

public interface IInventariosRepositorio extends JpaRepository<InventariosEntity, Integer>{

}
