package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.TarefaAvulsa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaAvulsaRepository extends JpaRepository<TarefaAvulsa, Long> {
}