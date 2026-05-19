package com.vidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.Entity.Cursos;

public interface CursosRepository extends JpaRepository<Cursos, Long> {

}
