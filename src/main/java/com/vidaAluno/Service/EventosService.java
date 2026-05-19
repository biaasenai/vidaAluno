package com.vidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vidaAluno.Entity.Eventos;
import com.vidaAluno.Repository.EventosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventosService {

	private final EventosRepository repository;

	public Eventos cadastrar(Eventos eventos) {
		return repository.save(eventos);
	}

	public List<Eventos> listar() {
		return repository.findAll();
	}

	public Eventos buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}

	public Eventos atualizar(Long id, Eventos eventos) {
		Eventos eventosExistente = buscarPorId(id);

		eventosExistente.setData(eventos.getData());
		eventosExistente.setDescricao(eventos.getDescricao());
		eventosExistente.setHorario(eventos.getHorario());
		eventosExistente.setLocal(eventos.getLocal());
		eventosExistente.setNome(eventos.getNome());
		eventosExistente.setTipo(eventos.getTipo());

		return repository.save(eventosExistente);
	}

	public void deletar(Long id) {
		Eventos eventos = buscarPorId(id);
		repository.delete(eventos);
	}
}

