package com.snsolutions.vidaplus.entity;

import java.util.Date;

import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToOne;


@Entity

public class Paciente extends Usuario {

	@OneToOne( cascade = CascadeType.ALL)
	@JoinColumn(name = "idProntuario", nullable = true)
	private Prontuario prontuario;

	public Paciente() {
		super();
	}

	public Paciente(Long id, String nome, String cpf, Date dataNascimento, String email, String senha) {
		super(id, nome, cpf, dataNascimento, email, senha);
		// TODO Auto-generated constructor stub
	}

	public Prontuario getProntuario() {
		return prontuario;
	}

	public void setProntuario(Prontuario prontuario) {
		this.prontuario = prontuario;
	}
	
	
	
}
