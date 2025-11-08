package com.senai.Desafio_III.repository;

import com.senai.Desafio_III.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {

    Optional<UsuarioModel> findByNomeDeUsuario(String nomeDeUsuario);

}
