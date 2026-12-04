package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.AquarioTanque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AquarioTanqueRepository extends JpaRepository<AquarioTanque, Long> {
}