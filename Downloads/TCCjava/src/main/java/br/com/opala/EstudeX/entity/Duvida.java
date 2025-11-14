package br.com.opala.EstudeX.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TBL_DUVIDA")
public class Duvida
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDuvida")
    private Integer id;
    @Column(name = "conteudo")
    private String conteudo;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "descricao")
    private String descricao;
    @Column(name = "momento")
    private LocalDateTime momento;
    @Column(name = "statusDuvida")
    private String statusDuvida;

    @ManyToOne
    @JoinColumn(name = "idUtilizador")
    private Utilizador utilizador;
}
