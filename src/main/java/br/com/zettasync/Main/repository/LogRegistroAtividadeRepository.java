package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.LogRegistroAtividade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogRegistroAtividadeRepository extends JpaRepository<LogRegistroAtividade, Long> {
}