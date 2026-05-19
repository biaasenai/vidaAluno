package com.vidaAluno.Service; 

import java.util.List;

import org.springframework.stereotype.Service;

import com.vidaAluno.Entity.Metas;    
import com.vidaAluno.Repository.MetasRepository; 

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetasService {

	private final MetasRepository repository;

	public Metas cadastrar(Metas metas) {
		return repository.save(metas);
	}

	public List<Metas> listar() {
		return repository.findAll();
	}

	public Metas buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Meta não encontrada"));
	}

	public Metas atualizar(Long id, Metas metas) {
		Metas metasExistente = buscarPorId(id);

		metasExistente.setCategoria(metas.getCategoria());
		metasExistente.setDescricao(metas.getDescricao());
		metasExistente.setPrazo(metas.getPrazo());
		metasExistente.setProgresso(metas.getProgresso());
		metasExistente.setStatus(metas.getStatus());
		metasExistente.setTitulo(metas.getTitulo());

		return repository.save(metasExistente);
	}

	public void deletar(Long id) {
		Metas metas = buscarPorId(id);
		repository.delete(metas);
	}
}