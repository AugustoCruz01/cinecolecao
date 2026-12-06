
package br.com.cinecolecao.controller;

import br.com.cinecolecao.dto.RegistroOcorrenciaRequestDTO;
import br.com.cinecolecao.dto.RegistroOcorrenciaResponseDTO;
import br.com.cinecolecao.service.RegistroOcorrenciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ocorrencias")
public class RegistroOcorrenciaController {

    private final RegistroOcorrenciaService registroOcorrenciaService;

    public RegistroOcorrenciaController(
            RegistroOcorrenciaService registroOcorrenciaService) {
        this.registroOcorrenciaService = registroOcorrenciaService;
    }

    // Cadastra uma nova ocorrência
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistroOcorrenciaResponseDTO cadastrar(
            @Valid @RequestBody RegistroOcorrenciaRequestDTO dto) {
        return registroOcorrenciaService.salvar(dto);
    }

    // Lista todas as ocorrências
    @GetMapping
    public List<RegistroOcorrenciaResponseDTO> listarTodas() {
        return registroOcorrenciaService.listarTodas();
    }

    // Busca uma ocorrência pelo ID
    @GetMapping("/{id}")
    public RegistroOcorrenciaResponseDTO buscarPorId(@PathVariable Long id) {
        return registroOcorrenciaService.buscarPorId(id);
    }

    // Atualiza uma ocorrência
    @PutMapping("/{id}")
    public RegistroOcorrenciaResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody RegistroOcorrenciaRequestDTO dto) {
        return registroOcorrenciaService.atualizar(id, dto);
    }

    // Exclui uma ocorrência
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        registroOcorrenciaService.excluir(id);
    }
}
