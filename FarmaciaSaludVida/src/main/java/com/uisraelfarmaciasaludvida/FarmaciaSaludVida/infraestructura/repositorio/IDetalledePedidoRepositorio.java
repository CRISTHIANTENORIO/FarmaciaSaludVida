package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.DetalledePedidoEntity;

public interface IDetalledePedidoRepositorio extends JpaRepository<DetalledePedidoEntity, Integer>{

}
