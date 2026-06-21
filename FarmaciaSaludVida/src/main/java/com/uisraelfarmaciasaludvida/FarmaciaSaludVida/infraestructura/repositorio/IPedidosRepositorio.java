package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.PedidosEntity;

public interface IPedidosRepositorio extends JpaRepository<PedidosEntity, Integer>{

}
