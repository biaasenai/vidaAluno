package com.vidaAluno.Service;

import org.springframework.stereotype.Service;

import com.vidaAluno.Entity.Usuario;
import com.vidaAluno.Repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

	private final UsuarioRepository repository;
	private Usuario usuarioLogado;

	public String cadastrar(Usuario usuario) {
		Usuario usuarioExistente = repository.findByEmail(usuario.getEmail());
		if (usuarioExistente != null) {
			return "Email já cadastrado";
		}

		repository.save(usuario);

		return "Usuario cadastrado";
	}

	public String login(Usuario usuario) {
		Usuario usuarioBanco = repository.findByEmail(usuario.getEmail());
		if (usuarioBanco == null) {
			return "Usuario não encontrado";
		}

		if (!usuarioBanco.getSenha().equals(usuario.getSenha())) {
			return "Senha incorreta";
		}
		usuarioLogado = usuarioBanco;
		return "Login realizado";
	}

	public Usuario logado() {
		return usuarioLogado;
	}

}

