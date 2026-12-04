package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.SemanaControle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SemanaControleRepository extends JpaRepository<SemanaControle, Long>{
}

//para salvar a semana junto com seus itens e registros, não é necessário
// criar repositórios próprios para ItemChecklistSemanal nem RegistroAtividade,
// porque os relacionamentos têm cascade = CascadeType.ALL em cada etapa
