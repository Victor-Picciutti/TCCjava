//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_DADOS_PAGAMENTO")
public class DadosPagamento
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DADOS_PAGAMENTO")
    private Long id;
    /*
    @Column(name = "TX_NOME")
    private String nome;
    @Column(name = "TX_NUMERO")
    private String numero;
    @Column(name = "TX_EXPIRACAO")
    private String expiracao;
    @Column(name = "TX_CODIGO")
    private String codigo;*/

    @OneToOne
    @JoinColumn(name = "ID_PAGAMENTO")
    private Pagamento pagamento;

}
