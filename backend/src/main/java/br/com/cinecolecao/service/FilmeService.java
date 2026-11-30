
package br.com.cinecolecao.service;

import br.com.cinecolecao.entity.Filme;
import br.com.cinecolecao.repository.FilmeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmeService {
    //bd
    private final FilmeRepository filmeRepository;

    public FilmeService(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }
//metodo que salva filme no banco de dados
    public Filme salvar(Filme filme) {
        return filmeRepository.save(filme);
    }
    //busca no repositorio uma lista com todos os filmes cadastrados no banco
    public List<Filme> listarTodos() {
        return filmeRepository.findAll();
    }
    //procura por id
    public Filme buscarPorId(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));
    }

}
