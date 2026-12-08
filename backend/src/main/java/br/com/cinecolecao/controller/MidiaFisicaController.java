
package br.com.cinecolecao.controller;

import br.com.cinecolecao.dto.MidiaFisicaRequestDTO;
import br.com.cinecolecao.dto.MidiaFisicaResponseDTO;
import br.com.cinecolecao.service.MidiaFisicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/midias")
public class MidiaFisicaController {

    private final MidiaFisicaService midiaFisicaService;

    public MidiaFisicaController(MidiaFisicaService midiaFisicaService) {
        this.midiaFisicaService = midiaFisicaService;
    }

    // Cadastra uma mídia física
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MidiaFisicaResponseDTO cadastrar(
            @Valid @RequestBody MidiaFisicaRequestDTO dto) {
        return midiaFisicaService.salvar(dto);
    }

    // Lista todas as mídias físicas
    @GetMapping
    public List<MidiaFisicaResponseDTO> listarTodas() {
        return midiaFisicaService.listarTodas();
    }

    // Busca uma mídia física pelo ID
    @GetMapping("/{id}")
    public MidiaFisicaResponseDTO buscarPorId(@PathVariable Long id) {
        return midiaFisicaService.buscarPorId(id);
    }

    // Atualiza uma mídia física
    @PutMapping("/{id}")
    public MidiaFisicaResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody MidiaFisicaRequestDTO dto) {
        return midiaFisicaService.atualizar(id, dto);
    }

    // Exclui uma mídia física
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        midiaFisicaService.excluir(id);
    }
}
