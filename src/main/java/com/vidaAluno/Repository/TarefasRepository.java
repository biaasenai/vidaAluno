package com.vidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vidaAluno.Entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas, Long> {

}
