//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.GeneroEnums;
import br.com.etec.cinehas.enums.TipoIngressoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_INGRESSO")
public class Ingresso
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_INGRESSO")
    private Integer id;
    @Column(name = "NR_PRECO")
    private Double preco;
    @Column(name = "TP_INGRESSO")
    @Enumerated(EnumType.STRING)
    private TipoIngressoEnum ingresso;

    @OneToOne
    @JoinColumn(name = "ID_ASSENTO")
    private Assento assento;

    @OneToOne
    @JoinColumn(name = "ID_SESSAO")
    private Sessao sessao;
}
