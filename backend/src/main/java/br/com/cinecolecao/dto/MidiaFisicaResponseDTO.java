
package br.com.cinecolecao.dto;

import java.math.BigDecimal;

public class MidiaFisicaResponseDTO {

    private Long id;
    private String formato;
    private String edicao;
    private Integer anoAquisicao;
    private String estadoConservacao;
    private String raridade;
    private BigDecimal valorEstimado;
    private String observacoes;
    private Long filmeId;
    private String tituloFilme;

    public MidiaFisicaResponseDTO() {
    }

    public MidiaFisicaResponseDTO(
            Long id,
            String formato,
            String edicao,
            Integer anoAquisicao,
            String estadoConservacao,
            String raridade,
            BigDecimal valorEstimado,
            String observacoes,
            Long filmeId,
            String tituloFilme
    ) {
        this.id = id;
        this.formato = formato;
        this.edicao = edicao;
        this.anoAquisicao = anoAquisicao;
        this.estadoConservacao = estadoConservacao;
        this.raridade = raridade;
        this.valorEstimado = valorEstimado;
        this.observacoes = observacoes;
        this.filmeId = filmeId;
        this.tituloFilme = tituloFilme;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(Long filmeId) {
        this.filmeId = filmeId;
    }

    public String getTituloFilme() {
        return tituloFilme;
    }

    public void setTituloFilme(String tituloFilme) {
        this.tituloFilme = tituloFilme;
    }
}
