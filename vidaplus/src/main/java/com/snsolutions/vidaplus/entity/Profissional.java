package com.snsolutions.vidaplus.entity;

import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;



@Entity
@Table(name="Profissional")

public class Profissional extends Usuario {

	
	
	
	public Profissional() {
		super();
	}

	@Column(name ="crm", nullable = false, unique= true)
	private String crm;

	public Profissional(Long id, String nome, String cpf, Date dataNascimento, String email, String senha) {
		super(id, nome, cpf, dataNascimento, email, senha);
	}

	public String getCrm() {
		return crm;
	}

	public void setCrm(String crm) {
		this.crm = crm;
	}
	
	
	
}
