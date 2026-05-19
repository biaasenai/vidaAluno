package com.vidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vidaAluno.Entity.Hobbies;
import com.vidaAluno.Repository.HobbiesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HobbiesService {

	private final HobbiesRepository repository;

	public Hobbies cadastrar(Hobbies hobbies) {
		return repository.save(hobbies);
	}

	public List<Hobbies> listar() {
		return repository.findAll();
	}

	public Hobbies buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Hobbie não encontrado"));
	}

	public Hobbies atualizar(Long id, Hobbies hobbies) {
		Hobbies hobbiesExistente = buscarPorId(id);

		hobbiesExistente.setCategoria(hobbies.getCategoria());
		hobbiesExistente.setNivelHabilidade(hobbies.getNivelHabilidade());
		hobbiesExistente.setNome(hobbies.getNome());
		hobbiesExistente.setPlataforma(hobbies.getPlataforma());
		hobbiesExistente.setStatus(hobbies.getStatus());
		hobbiesExistente.setTempoSemanal(hobbies.getTempoSemanal());

		return repository.save(hobbiesExistente);
	}

	public void deletar(Long id) {
		Hobbies hobbies = buscarPorId(id);
		repository.delete(hobbies);
	}
}
