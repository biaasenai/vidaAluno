package com.vidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
