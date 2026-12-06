
package br.com.cinecolecao.service;

import br.com.cinecolecao.dto.RegistroOcorrenciaRequestDTO;
import br.com.cinecolecao.dto.RegistroOcorrenciaResponseDTO;
import br.com.cinecolecao.entity.MidiaFisica;
import br.com.cinecolecao.entity.RegistroOcorrencia;
import br.com.cinecolecao.exception.MidiaFisicaNaoEncontradaException;
import br.com.cinecolecao.exception.RegistroOcorrenciaNaoEncontradaException;
import br.com.cinecolecao.repository.MidiaFisicaRepository;
import br.com.cinecolecao.repository.RegistroOcorrenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistroOcorrenciaService {

    private final RegistroOcorrenciaRepository registroOcorrenciaRepository;
    private final MidiaFisicaRepository midiaFisicaRepository;

    public RegistroOcorrenciaService(
            RegistroOcorrenciaRepository registroOcorrenciaRepository,
            MidiaFisicaRepository midiaFisicaRepository) {
        this.registroOcorrenciaRepository = registroOcorrenciaRepository;
        this.midiaFisicaRepository = midiaFisicaRepository;
    }

    // Cadastra uma nova ocorrência
    public RegistroOcorrenciaResponseDTO salvar(RegistroOcorrenciaRequestDTO dto) {

        MidiaFisica midiaFisica = buscarMidiaFisicaPorId(dto.getMidiaFisicaId());

        RegistroOcorrencia registro = new RegistroOcorrencia(
                dto.getTipoOcorrencia(),
                dto.getDescricao(),
                dto.getDataOcorrencia(),
                dto.getSituacao(),
                midiaFisica
        );

        RegistroOcorrencia registroSalvo =
                registroOcorrenciaRepository.save(registro);

        return converterParaResponseDTO(registroSalvo);
    }

    // Lista todas as ocorrências
    public List<RegistroOcorrenciaResponseDTO> listarTodas() {
        return registroOcorrenciaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    // Busca uma ocorrência pelo ID
    public RegistroOcorrenciaResponseDTO buscarPorId(Long id) {
        RegistroOcorrencia registro = buscarEntidadePorId(id);
        return converterParaResponseDTO(registro);
    }

    // Localiza uma ocorrência no banco de dados
    private RegistroOcorrencia buscarEntidadePorId(Long id) {
        return registroOcorrenciaRepository.findById(id)
                .orElseThrow(() -> new RegistroOcorrenciaNaoEncontradaException(
                        "Registro de ocorrência não encontrado com ID: " + id));
    }

    // Localiza a mídia física relacionada à ocorrência
    private MidiaFisica buscarMidiaFisicaPorId(Long id) {
        return midiaFisicaRepository.findById(id)
                .orElseThrow(() -> new MidiaFisicaNaoEncontradaException(
                        "Mídia física não encontrada com ID: " + id));
    }

    // Atualiza uma ocorrência existente
    public RegistroOcorrenciaResponseDTO atualizar(
            Long id, RegistroOcorrenciaRequestDTO dto) {

        RegistroOcorrencia registroExistente = buscarEntidadePorId(id);

        MidiaFisica midiaFisica = buscarMidiaFisicaPorId(dto.getMidiaFisicaId());

        registroExistente.setTipoOcorrencia(dto.getTipoOcorrencia());
        registroExistente.setDescricao(dto.getDescricao());
        registroExistente.setDataOcorrencia(dto.getDataOcorrencia());
        registroExistente.setSituacao(dto.getSituacao());
        registroExistente.setMidiaFisica(midiaFisica);

        RegistroOcorrencia registroAtualizado =
                registroOcorrenciaRepository.save(registroExistente);

        return converterParaResponseDTO(registroAtualizado);
    }

    // Exclui uma ocorrência
    public void excluir(Long id) {
        RegistroOcorrencia registro = buscarEntidadePorId(id);
        registroOcorrenciaRepository.delete(registro);
    }

    // Converte a entidade em DTO para enviar os dados na resposta da API
    private RegistroOcorrenciaResponseDTO converterParaResponseDTO(
            RegistroOcorrencia registro) {

        return new RegistroOcorrenciaResponseDTO(
                registro.getId(),
                registro.getTipoOcorrencia(),
                registro.getDescricao(),
                registro.getDataOcorrencia(),
                registro.getSituacao(),
                registro.getMidiaFisica().getId(),
                registro.getMidiaFisica().getFormato(),
                registro.getMidiaFisica().getFilme().getTitulo()
        );
    }
}
