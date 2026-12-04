package br.com.zettasync.Main.repository;

import br.com.zettasync.Main.entity.AquarioTanque;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository = classe responsável por conversar com o banco de dados.
// Ao estender JpaRepository<AquarioTanque, Long>, ganhamos PRONTOS (sem escrever SQL):
//   save(obj)      -> insere (id novo) ou atualiza (id existente)
//   findById(id)   -> busca um registro pelo id
//   findAll()      -> busca todos os registros
//   delete(...)    -> apaga (NÃO usaremos: o LAO nunca apaga, só desativa)
public interface AquarioTanqueRepository extends JpaRepository<AquarioTanque, Long> {

    List<AquarioTanque> findByAtivo(boolean ativo, Sort ordenacao);

    List<AquarioTanque> findBySetorIgnoreCase(String setor, Sort ordenacao);

    List<AquarioTanque> findBySetorIgnoreCaseAndAtivo(String setor, boolean ativo, Sort ordenacao);
}
