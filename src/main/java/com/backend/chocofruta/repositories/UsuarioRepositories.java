package com.backend.chocofruta.repositories;

import org.springframework.data.repository.CrudRepository;
import com.backend.chocofruta.entities.Usuario;
import java.util.Optional;

public interface UsuarioRepositories extends CrudRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}