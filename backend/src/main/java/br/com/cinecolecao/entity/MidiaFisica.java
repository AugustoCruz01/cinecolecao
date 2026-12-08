
package br.com.cinecolecao.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;

@Entity
public class MidiaFisica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String formato;
    private String edicao;
    private Integer anoAquisicao;
    private String estadoConservacao;
    private String raridade;
    private BigDecimal valorEstimado;
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "filme_id", nullable = false)
    private Filme filme;

    @OneToMany(mappedBy = "midiaFisica")
    private List<RegistroOcorrencia> registrosOcorrencia = new ArrayList<>();

    protected MidiaFisica() {
    }

    public MidiaFisica(String formato, String edicao, Integer anoAquisicao,
                       String estadoConservacao, String raridade,
                       BigDecimal valorEstimado, String observacoes, Filme filme) {
        this.formato = formato;
        this.edicao = edicao;
        this.anoAquisicao = anoAquisicao;
        this.estadoConservacao = estadoConservacao;
        this.raridade = raridade;
        this.valorEstimado = valorEstimado;
        this.observacoes = observacoes;
        this.filme = filme;
    }

    public Long getId() {
        return id;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    public Integer getAnoAquisicao() {
        return anoAquisicao;
    }

    public void setAnoAquisicao(Integer anoAquisicao) {
        this.anoAquisicao = anoAquisicao;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public void setEstadoConservacao(String estadoConservacao) {
        this.estadoConservacao = estadoConservacao;
    }

    public String getRaridade() {
        return raridade;
    }

    public void setRaridade(String raridade) {
        this.raridade = raridade;
    }

    public BigDecimal getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(BigDecimal valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }
    public List<RegistroOcorrencia> getRegistrosOcorrencia() {
        return registrosOcorrencia;
    }
}
