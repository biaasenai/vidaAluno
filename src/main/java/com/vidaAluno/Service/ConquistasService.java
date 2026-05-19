package com.vidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vidaAluno.Entity.Conquistas;
import com.vidaAluno.Repository.ConquistasRepository;

import lombok.RequiredArgsConstructor;
	@Service
	@RequiredArgsConstructor
	public class ConquistasService {

		private final ConquistasRepository repository;

		public Conquistas cadastrar(Conquistas conquistas) {
			return repository.save(conquistas);
		}

		public List<Conquistas> listar() {
			return repository.findAll();
		}

		public Conquistas buscarPorId(Long id) {
			return repository.findById(id).orElseThrow(() -> new RuntimeException("Conquista não encontrada"));
		}

		public Conquistas atualizar(Long id, Conquistas conquistas) {
			Conquistas conquistasExistente = buscarPorId(id);

			conquistasExistente.setCategoria(conquistas.getCategoria());
			conquistasExistente.setDataConquista(conquistas.getDataConquista());
			conquistasExistente.setDescricao(conquistas.getDescricao());
			conquistasExistente.setNivel(conquistas.getNivel());
			conquistasExistente.setPontuacao(conquistas.getPontuacao());
			conquistasExistente.setTitulo(conquistas.getTitulo());

			return repository.save(conquistasExistente);
		}

		public void deletar(Long id) {
			Conquistas conquistas = buscarPorId(id);
			repository.delete(conquistas);
		}
	}


