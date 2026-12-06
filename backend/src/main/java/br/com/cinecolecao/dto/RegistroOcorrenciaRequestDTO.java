
package br.com.cinecolecao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class RegistroOcorrenciaRequestDTO {

    @NotBlank(message = "O tipo da ocorrência é obrigatório.")
    private String tipoOcorrencia;

    @NotBlank(message = "A descrição é obrigatória.")
    private String descricao;

    @NotNull(message = "A data da ocorrência é obrigatória.")
    private LocalDate dataOcorrencia;

    @NotBlank(message = "A situação da ocorrência é obrigatória.")
    private String situacao;

    @NotNull(message = "O ID da mídia física é obrigatório.")
    @Positive(message = "O ID da mídia física deve ser maior que zero.")
    private Long midiaFisicaId;

    public RegistroOcorrenciaRequestDTO() {
    }

    public String getTipoOcorrencia() {
        return tipoOcorrencia;
    }

    public void setTipoOcorrencia(String tipoOcorrencia) {
        this.tipoOcorrencia = tipoOcorrencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataOcorrencia() {
        return dataOcorrencia;
    }

    public void setDataOcorrencia(LocalDate dataOcorrencia) {
        this.dataOcorrencia = dataOcorrencia;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public Long getMidiaFisicaId() {
        return midiaFisicaId;
    }

    public void setMidiaFisicaId(Long midiaFisicaId) {
        this.midiaFisicaId = midiaFisicaId;
    }
}
