
package br.com.cinecolecao.service;

import br.com.cinecolecao.dto.MidiaFisicaRequestDTO;
import br.com.cinecolecao.dto.MidiaFisicaResponseDTO;
import br.com.cinecolecao.entity.Filme;
import br.com.cinecolecao.entity.MidiaFisica;
import br.com.cinecolecao.exception.ExclusaoNaoPermitidaException;
import br.com.cinecolecao.exception.FilmeNaoEncontradoException;
import br.com.cinecolecao.exception.MidiaFisicaNaoEncontradaException;
import br.com.cinecolecao.repository.FilmeRepository;
import br.com.cinecolecao.repository.MidiaFisicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MidiaFisicaService {

    private final MidiaFisicaRepository midiaFisicaRepository;
    private final FilmeRepository filmeRepository;

    public MidiaFisicaService(
            MidiaFisicaRepository midiaFisicaRepository,
            FilmeRepository filmeRepository) {
        this.midiaFisicaRepository = midiaFisicaRepository;
        this.filmeRepository = filmeRepository;
    }

    // Cadastra uma nova mídia física
    public MidiaFisicaResponseDTO salvar(MidiaFisicaRequestDTO dto) {

        Filme filme = buscarFilmePorId(dto.getFilmeId());

        MidiaFisica midiaFisica = new MidiaFisica(
                dto.getFormato(),
                dto.getEdicao(),
                dto.getAnoAquisicao(),
                dto.getEstadoConservacao(),
                dto.getRaridade(),
                dto.getValorEstimado(),
                dto.getObservacoes(),
                filme
        );

        MidiaFisica midiaSalva = midiaFisicaRepository.save(midiaFisica);

        return converterParaResponseDTO(midiaSalva);
    }

    // Lista todas as mídias físicas
    public List<MidiaFisicaResponseDTO> listarTodas() {
        return midiaFisicaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    // Busca uma mídia física pelo ID
    public MidiaFisicaResponseDTO buscarPorId(Long id) {
        MidiaFisica midiaFisica = buscarEntidadePorId(id);
        return converterParaResponseDTO(midiaFisica);
    }

    // Localiza uma mídia física no banco de dados
    private MidiaFisica buscarEntidadePorId(Long id) {
        return midiaFisicaRepository.findById(id)
                .orElseThrow(() -> new MidiaFisicaNaoEncontradaException(
                        "Mídia física não encontrada com ID: " + id));
    }

    // Localiza o filme relacionado à mídia física
    private Filme buscarFilmePorId(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new FilmeNaoEncontradoException(
                        "Filme não encontrado com ID: " + id));
    }

    // Atualiza uma mídia física existente
    public MidiaFisicaResponseDTO atualizar(
            Long id, MidiaFisicaRequestDTO dto) {

        MidiaFisica midiaExistente = buscarEntidadePorId(id);

        Filme filme = buscarFilmePorId(dto.getFilmeId());

        midiaExistente.setFormato(dto.getFormato());
        midiaExistente.setEdicao(dto.getEdicao());
        midiaExistente.setAnoAquisicao(dto.getAnoAquisicao());
        midiaExistente.setEstadoConservacao(dto.getEstadoConservacao());
        midiaExistente.setRaridade(dto.getRaridade());
        midiaExistente.setValorEstimado(dto.getValorEstimado());
        midiaExistente.setObservacoes(dto.getObservacoes());
        midiaExistente.setFilme(filme);

        MidiaFisica midiaAtualizada =
                midiaFisicaRepository.save(midiaExistente);

        return converterParaResponseDTO(midiaAtualizada);
    }

    // Exclui uma mídia física
    public void excluir(Long id) {

        MidiaFisica midiaFisica = buscarEntidadePorId(id);

        if (!midiaFisica.getRegistrosOcorrencia().isEmpty()) {
            throw new ExclusaoNaoPermitidaException(
                    "Não é possível excluir esta mídia física porque existem registros de ocorrência vinculados a ela."
            );
        }

        midiaFisicaRepository.delete(midiaFisica);
    }

    // Converte a entidade em DTO para enviar os dados na resposta da API
    private MidiaFisicaResponseDTO converterParaResponseDTO(
            MidiaFisica midiaFisica) {

        return new MidiaFisicaResponseDTO(
                midiaFisica.getId(),
                midiaFisica.getFormato(),
                midiaFisica.getEdicao(),
                midiaFisica.getAnoAquisicao(),
                midiaFisica.getEstadoConservacao(),
                midiaFisica.getRaridade(),
                midiaFisica.getValorEstimado(),
                midiaFisica.getObservacoes(),
                midiaFisica.getFilme().getId(),
                midiaFisica.getFilme().getTitulo()
        );
    }
}
