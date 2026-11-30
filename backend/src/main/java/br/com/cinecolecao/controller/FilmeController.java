
package br.com.cinecolecao.controller;

import br.com.cinecolecao.entity.Filme;
import br.com.cinecolecao.service.FilmeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService filmeService;

    public FilmeController(FilmeService filmeService) {
        this.filmeService = filmeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Filme cadastrar(@RequestBody Filme filme) {
        return filmeService.salvar(filme);
    }
//permite funcionamento lado cliente e retorna a lista
    @GetMapping
    public List<Filme> listarTodos() {
        return filmeService.listarTodos();
    }
//criar rota atravez do id
    @GetMapping("/{id}")
    public Filme buscarPorId(@PathVariable Long id) {
        return filmeService.buscarPorId(id);
    }

}
