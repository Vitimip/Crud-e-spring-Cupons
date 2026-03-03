package com.senai.vitor.cupons_de_desconto.entidades;

import jakarta.persistence.*;
import com.senai.vitor.cupons_de_desconto.entidades.Tipo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Objects;

@Entity
@Table(name = "TB_CUPONS")
public class Cupom {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id_cupom;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false)
    private Tipo tipo;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private BigDecimal valorMinimoCarrinho;

    @Column(nullable = false)
    private BigDecimal descontoMaximo;

    @Column(nullable = false)
    private OffsetDateTime inicioVigencia;

    @Column(nullable = false)
    private OffsetDateTime fimVigencia;

    @Column
    private int limiteDeUsos;

    @Column(nullable = false)
    private int quantidadeDeUsos = 0;

    @Column(nullable = false)
    private boolean ativo;

    public Cupom() {}

    public Cupom(Long id_cupom, String codigo, Tipo tipo, BigDecimal valor, BigDecimal valorMinimoCarrinho, BigDecimal descontoMaximo, OffsetDateTime inicioVigencia, OffsetDateTime fimVigencia, int limiteDeUsos, int quantidadeDeUsos, boolean ativo) {
        this.id_cupom = id_cupom;
        this.codigo = codigo;
        this.tipo = tipo;
        this.valor = valor;
        this.valorMinimoCarrinho = valorMinimoCarrinho;
        this.descontoMaximo = descontoMaximo;
        this.inicioVigencia = inicioVigencia;
        this.fimVigencia = fimVigencia;
        this.limiteDeUsos = limiteDeUsos;
        this.quantidadeDeUsos = quantidadeDeUsos;
        this.ativo = ativo;
    }

    public long getId() {
        return id_cupom;
    }

    public void setId(long id) {
        this.id_cupom = id_cupom;
    }

    public String getCodigo() {
        if(codigo == codigo) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }else{
            return codigo;
        }
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Tipo getTipo() {
        if(tipo == Tipo.PERCENTUAL){
            valor = (BigDecimal.valueOf(0.01));
            valor = (BigDecimal.valueOf(100.00));
            if (descontoMaximo != null) {
                descontoMaximo = (BigDecimal.valueOf(0));
            }
        if(tipo == Tipo.VALOR_FIXO){
            valor = (BigDecimal.valueOf(0));
            valor = (BigDecimal.valueOf(9999999.99));
            descontoMaximo = null;
        }
        return tipo;
    }else{
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal getValorMinimoCarrinho() {
       valorMinimoCarrinho = (BigDecimal.valueOf(0));
        valorMinimoCarrinho = (BigDecimal.valueOf(9999999.99));
        return valorMinimoCarrinho;
    }

    public BigDecimal getDescontoMaximo() {
        return descontoMaximo;
    }

    public void setDescontoMaximo(BigDecimal descontoMaximo) {
        this.descontoMaximo = descontoMaximo;
    }

    public OffsetDateTime getInicioVigencia() {
        if(inicioVigencia.isBefore(fimVigencia)) {
            return OffsetDateTime.now();
        }else{
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
    }

    public void setInicioVigencia(OffsetDateTime inicioVigencia) {
        this.inicioVigencia = inicioVigencia;
    }

    public OffsetDateTime getFimVigencia() {
        return fimVigencia;
    }

    public void setFimVigencia(OffsetDateTime fimVigencia) {
        this.fimVigencia = fimVigencia;
    }

    public int getLimiteDeUsos() {
        if(limiteDeUsos <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }else{
            return limiteDeUsos;
        }
    }

    public void setLimiteDeUsos(int limiteDeUsos) {
        this.limiteDeUsos = limiteDeUsos;
    }

    public int getQuantidadeDeUsos() {
        return quantidadeDeUsos;
    }

    public void setQuantidadeDeUsos(int quantidadeDeUsos) {
        this.quantidadeDeUsos = quantidadeDeUsos;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cupom cupom = (Cupom) o;
        return id_cupom == cupom.id_cupom && limiteDeUsos == cupom.limiteDeUsos && quantidadeDeUsos == cupom.quantidadeDeUsos && ativo == cupom.ativo && Objects.equals(codigo, cupom.codigo) && tipo == cupom.tipo && Objects.equals(valor, cupom.valor) && Objects.equals(valorMinimoCarrinho, cupom.valorMinimoCarrinho) && Objects.equals(descontoMaximo, cupom.descontoMaximo) && Objects.equals(inicioVigencia, cupom.inicioVigencia) && Objects.equals(fimVigencia, cupom.fimVigencia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_cupom, codigo, tipo, valor, valorMinimoCarrinho, descontoMaximo, inicioVigencia, fimVigencia, limiteDeUsos, quantidadeDeUsos, ativo);
    }

    @Override
    public String toString() {
        return "Cupom{" +
                "id=" + id_cupom +
                ", codigo='" + codigo + '\'' +
                ", tipo=" + tipo +
                ", valor=" + valor +
                ", valorMinimoCarrinho=" + valorMinimoCarrinho +
                ", descontoMaximo=" + descontoMaximo +
                ", inicioVigencia=" + inicioVigencia +
                ", fimVigencia=" + fimVigencia +
                ", limiteDeUsos=" + limiteDeUsos +
                ", quantidadeDeUsos=" + quantidadeDeUsos +
                ", ativo=" + ativo +
                '}';
    }
}
