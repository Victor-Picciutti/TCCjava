//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.ClassificaoIndicativaEnum;
import br.com.etec.cinehas.enums.GeneroEnums;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FILME")
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FILME")
    private Long id;
    @Column(name = "TX_NOME")
    private String nome;
    @Column(name = "NR_DURACAO")
    private Integer duracao;
    @Column(name = "TP_GENERO")
    @Enumerated(EnumType.STRING)
    private GeneroEnums genero;
    @Column(name = "TP_CLASSIFICACAO")
    @Enumerated(EnumType.STRING)
    private ClassificaoIndicativaEnum classificaoIndicativa;
    @Column(name = "TX_CAPA")
    private String capa;
    @Column(name = "TX_DIRETOR")
    private String diretor;
    @Column(name = "TX_ELENCO")
    private String elenco;
    @Column(name = "TX_DESCRICAO")
    private String descricao;
    @Column(name = "NR_ANO")
    private Integer ano;
    @Column(name = "NR_AVALIACAO")
    private double avaliacao;

}


















































































































