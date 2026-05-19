package com.vidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.Entity.Eventos;

public interface EventosRepository extends JpaRepository<Eventos, Long> {

}