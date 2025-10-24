//Victor Picciutti-251405 e Miguel Santana-212048//

package br.com.etec.cinehas.entity;

import br.com.etec.cinehas.enums.ClassificaoIndicativaEnum;
import br.com.etec.cinehas.enums.StatusPagamentoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TBL_PAGAMENTO")
public class Pagamento
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PAGAMENTO")
    private Long id;
    @Column(name = "NR_VALOR")
    private double valor;
    @Column(name = "TP_STATUS")
    @Enumerated(EnumType.STRING)
    private StatusPagamentoEnum statusPagamento;

    @OneToOne
    @JoinColumn(name = "ID_PEDIDO")
    private Pedido pedido;
    @ManyToOne
    @JoinColumn(name = "ID_FORMA_PAGAMENTO")
    private FormaPagamento formaPagamento;
}
