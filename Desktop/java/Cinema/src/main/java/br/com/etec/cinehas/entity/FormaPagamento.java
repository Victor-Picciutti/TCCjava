//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.ClassificaoIndicativaEnum;
import br.com.etec.cinehas.enums.TipoFormaPagamentoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_FORMA_PAGAMENTO")
public class FormaPagamento
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FORMA_PAGAMENTO")
    private Long id;
    @Column(name = "TX_NOME")
    private String nome;
    @Column(name = "TP_TIPO")
    @Enumerated(EnumType.STRING)
    private TipoFormaPagamentoEnum tipoPagamento;


}
