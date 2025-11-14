package br.com.opala.EstudeX.repository;

import br.com.opala.EstudeX.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Integer>
{

}