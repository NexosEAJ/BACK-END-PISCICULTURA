package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}