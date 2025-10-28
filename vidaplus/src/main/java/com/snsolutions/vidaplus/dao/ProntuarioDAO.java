package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Prontuario;


@Repository
public interface ProntuarioDAO extends JpaRepository<Prontuario, Long> {

}
