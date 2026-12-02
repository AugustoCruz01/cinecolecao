
package br.com.cinecolecao.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class RegistroOcorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoOcorrencia;
    private String descricao;
    private LocalDate dataOcorrencia;
    private String situacao;

    @ManyToOne
    @JoinColumn(name = "midia_fisica_id", nullable = false)
    private MidiaFisica midiaFisica;

    protected RegistroOcorrencia() {
    }

    public RegistroOcorrencia(String tipoOcorrencia, String descricao,
                              LocalDate dataOcorrencia, String situacao,
                              MidiaFisica midiaFisica) {
        this.tipoOcorrencia = tipoOcorrencia;
        this.descricao = descricao;
        this.dataOcorrencia = dataOcorrencia;
        this.situacao = situacao;
        this.midiaFisica = midiaFisica;
    }

    public Long getId() {
        return id;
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

    public MidiaFisica getMidiaFisica() {
        return midiaFisica;
    }

    public void setMidiaFisica(MidiaFisica midiaFisica) {
        this.midiaFisica = midiaFisica;
    }
}
