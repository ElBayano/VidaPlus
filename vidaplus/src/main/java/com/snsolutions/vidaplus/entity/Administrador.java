package com.snsolutions.vidaplus.entity;

import java.util.Date;

import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;

import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;
@Entity


public class Administrador extends Usuario{

	
	
	public Administrador() {};

	public Administrador(Long id, String nome, String cpf, Date dataNascimento, String email, String senha) {
		super(id, nome, cpf, dataNascimento, email, senha);
		// TODO Auto-generated constructor stub
	}


	
	
}
