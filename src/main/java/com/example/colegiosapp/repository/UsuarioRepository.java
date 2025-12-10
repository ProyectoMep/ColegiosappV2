package com.example.colegiosapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.colegiosapp.entity.Usuario;


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);

    /**
     * Busca un usuario por el número de documento. Se usa para evitar
     * registrar dos cuentas con la misma identificación.
     *
     * @param numeroDocumento número de documento del usuario
     * @return usuario con ese número de documento si existe
     */
    Optional<Usuario> findByNumeroDocumento(String numeroDocumento);
}