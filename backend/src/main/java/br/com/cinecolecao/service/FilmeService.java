
package br.com.cinecolecao.service;

import br.com.cinecolecao.dto.FilmeRequestDTO;
import br.com.cinecolecao.dto.FilmeResponseDTO;
import br.com.cinecolecao.entity.Filme;
import br.com.cinecolecao.exception.ExclusaoNaoPermitidaException;
import br.com.cinecolecao.exception.FilmeNaoEncontradoException;
import br.com.cinecolecao.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository filmeRepository;

    public FilmeService(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    // Cadastra um novo filme
    public FilmeResponseDTO salvar(FilmeRequestDTO dto) {

        Filme filme = new Filme(
                dto.getTitulo(),
                dto.getDiretor(),
                dto.getAnoLancamento(),
                dto.getGenero(),
                dto.getDuracao(),
                dto.getClassificacaoIndicativa(),
                dto.getSinopse()
        );

        Filme filmeSalvo = filmeRepository.save(filme);

        return converterParaResponseDTO(filmeSalvo);
    }

    // Lista todos os filmes
    public List<FilmeResponseDTO> listarTodos() {

        return filmeRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    // Busca um filme pelo ID
    public FilmeResponseDTO buscarPorId(Long id) {

        Filme filme = buscarEntidadePorId(id);

        return converterParaResponseDTO(filme);
    }

    // Busca a entidade pelo ID
    private Filme buscarEntidadePorId(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new FilmeNaoEncontradoException(
                        "Filme não encontrado com ID: " + id
                ));
    }

    // Atualiza um filme existente
    public FilmeResponseDTO atualizar(Long id, FilmeRequestDTO dto) {

        Filme filmeExistente = buscarEntidadePorId(id);

        filmeExistente.setTitulo(dto.getTitulo());
        filmeExistente.setDiretor(dto.getDiretor());
        filmeExistente.setAnoLancamento(dto.getAnoLancamento());
        filmeExistente.setGenero(dto.getGenero());
        filmeExistente.setDuracao(dto.getDuracao());
        filmeExistente.setClassificacaoIndicativa(dto.getClassificacaoIndicativa());
        filmeExistente.setSinopse(dto.getSinopse());

        Filme filmeAtualizado = filmeRepository.save(filmeExistente);

        return converterParaResponseDTO(filmeAtualizado);
    }

    // Exclui um filme pelo ID
    public void excluir(Long id) {

        Filme filme = buscarEntidadePorId(id);

        if (!filme.getMidiasFisicas().isEmpty()) {
            throw new ExclusaoNaoPermitidaException(
                    "Não é possível excluir este filme porque existem mídias físicas vinculadas a ele."
            );
        }

        filmeRepository.delete(filme);
    }

    // Converte a entidade Filme em FilmeResponseDTO
    private FilmeResponseDTO converterParaResponseDTO(Filme filme) {

        return new FilmeResponseDTO(
                filme.getId(),
                filme.getTitulo(),
                filme.getDiretor(),
                filme.getAnoLancamento(),
                filme.getGenero(),
                filme.getDuracao(),
                filme.getClassificacaoIndicativa(),
                filme.getSinopse()
        );
    }
}
