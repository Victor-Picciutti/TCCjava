package br.com.opala.EstudeX.entity;

import br.com.opala.EstudeX.enums.TipoUtilizadorEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_ALUNO")
public class Aluno
{
    @Id
    @Column(name = "idUtilizador")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "cpf")
    private String cpf;
    @Column(name = "uf", length = 2, columnDefinition = "CHAR(2)")
    private String uf;
    @Column(name = "cidade")
    private String cidade;
    @Column(name = "tipoUtilizador")
    @Enumerated(EnumType.STRING)
    private TipoUtilizadorEnum tipoUtilizador;
    @Column(name = "serie")
    private String serie;
}
