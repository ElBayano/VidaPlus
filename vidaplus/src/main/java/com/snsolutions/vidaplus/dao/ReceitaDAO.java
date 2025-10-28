package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Receita;


@Repository
public interface ReceitaDAO extends JpaRepository<Receita, Long> {

}
