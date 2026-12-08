
package br.com.cinecolecao.dto;

import java.time.LocalDate;

public class RegistroOcorrenciaResponseDTO {

    private Long id;
    private String tipoOcorrencia;
    private String descricao;
    private LocalDate dataOcorrencia;
    private String situacao;
    private Long midiaFisicaId;
    private String formatoMidia;
    private String tituloFilme;

    public RegistroOcorrenciaResponseDTO() {
    }

    public RegistroOcorrenciaResponseDTO(
            Long id,
            String tipoOcorrencia,
            String descricao,
            LocalDate dataOcorrencia,
            String situacao,
            Long midiaFisicaId,
            String formatoMidia,
            String tituloFilme
    ) {
        this.id = id;
        this.tipoOcorrencia = tipoOcorrencia;
        this.descricao = descricao;
        this.dataOcorrencia = dataOcorrencia;
        this.situacao = situacao;
        this.midiaFisicaId = midiaFisicaId;
        this.formatoMidia = formatoMidia;
        this.tituloFilme = tituloFilme;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipoOcorrencia() { return tipoOcorrencia; }
    public void setTipoOcorrencia(String tipoOcorrencia) { this.tipoOcorrencia = tipoOcorrencia; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getDataOcorrencia() { return dataOcorrencia; }
    public void setDataOcorrencia(LocalDate dataOcorrencia) { this.dataOcorrencia = dataOcorrencia; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public Long getMidiaFisicaId() { return midiaFisicaId; }
    public void setMidiaFisicaId(Long midiaFisicaId) { this.midiaFisicaId = midiaFisicaId; }

    public String getFormatoMidia() { return formatoMidia; }
    public void setFormatoMidia(String formatoMidia) { this.formatoMidia = formatoMidia; }

    public String getTituloFilme() { return tituloFilme; }
    public void setTituloFilme(String tituloFilme) { this.tituloFilme = tituloFilme; }
}
