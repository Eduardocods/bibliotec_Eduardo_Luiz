package br.escola.bibliotec.repository;

import br.escola.bibliotec.model.Leitor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {

}