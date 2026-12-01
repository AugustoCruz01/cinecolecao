
package br.com.cinecolecao.controller;

import br.com.cinecolecao.dto.FilmeRequestDTO;
import br.com.cinecolecao.dto.FilmeResponseDTO;
import br.com.cinecolecao.service.FilmeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService filmeService;

    public FilmeController(FilmeService filmeService) {
        this.filmeService = filmeService;
    }

    // Cadastra um novo filme
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilmeResponseDTO cadastrar(@Valid @RequestBody FilmeRequestDTO filme) {
        return filmeService.salvar(filme);
    }

    // Lista todos os filmes
    @GetMapping
    public List<FilmeResponseDTO> listarTodos() {
        return filmeService.listarTodos();
    }

    // Busca um filme pelo ID
    @GetMapping("/{id}")
    public FilmeResponseDTO buscarPorId(@PathVariable Long id) {
        return filmeService.buscarPorId(id);
    }

    // Atualiza um filme existente
    @PutMapping("/{id}")
    public FilmeResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody FilmeRequestDTO filme) {
        return filmeService.atualizar(id, filme);
    }

    // Exclui um filme pelo ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        filmeService.excluir(id);
    }
}
