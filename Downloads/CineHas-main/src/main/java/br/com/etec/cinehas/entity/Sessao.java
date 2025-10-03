//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name = "TBL_SESSAO")
public class Sessao
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SESSAO")
    private Long id;
    @Column(name = "DT_DATA")
    private LocalDate data;
    @Column(name = "HR_HORARIO")
    private LocalTime horario;
    @Column(name = "NR_PRECO")
    private Double preco;

    @ManyToOne
    @JoinColumn(name = "ID_SALA")
    private Sala sala;

    @ManyToOne
    @JoinColumn(name = "ID_FILME")
    private Filme filme;


}
