package com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisraelfarmaciasaludvida.FarmaciaSaludVida.infraestructura.persistencia.jpa.ProductosEntity;

public interface IProductosRepositorio extends JpaRepository<ProductosEntity, Integer>{

}
