
package br.com.cinecolecao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class MidiaFisicaRequestDTO {

    @NotBlank(message = "O formato da mídia é obrigatório.")
    private String formato;

    private String edicao;

    @NotNull(message = "O ano de aquisição é obrigatório.")
    @Positive(message = "O ano de aquisição deve ser maior que zero.")
    private Integer anoAquisicao;

    @NotBlank(message = "O estado de conservação é obrigatório.")
    private String estadoConservacao;

    @NotBlank(message = "A raridade é obrigatória.")
    private String raridade;

    @Positive(message = "O valor estimado deve ser maior que zero.")
    private BigDecimal valorEstimado;

    private String observacoes;

    @NotNull(message = "O ID do filme é obrigatório.")
    @Positive(message = "O ID do filme deve ser maior que zero.")
    private Long filmeId;

    public MidiaFisicaRequestDTO() {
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
}
