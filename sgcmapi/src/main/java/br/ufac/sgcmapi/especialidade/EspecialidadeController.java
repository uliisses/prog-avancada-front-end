package br.ufac.sgcmapi.especialidade;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.ufac.sgcmapi.excecao.RespostaErro;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/config/especialidade")
@Tag(name = "Especialidade", description = "Endpoints para gerenciar especialidades")
public class EspecialidadeController {
    private final EspecialidadeService servico;

    public EspecialidadeController(EspecialidadeService servico) {
        this.servico = servico;
    }

    @GetMapping(value = "/consultar", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter todas as especialidades",
        description = "Obtém uma lista de especialidades com opção de filtro e paginação."
    )
    public ResponseEntity<Page<Especialidade>> consultar(
            @RequestParam(required = false) String termoBusca,
            @RequestParam(required = false, defaultValue = "true") boolean paginado,
            @SortDefault(sort = "nome", direction = Sort.Direction.ASC)
            @ParameterObject Pageable paginacao) {
        if (!paginado) {
            paginacao = Pageable.unpaged(paginacao.getSort());
        }
        var registros = servico.consultar(termoBusca, paginacao);
        return ResponseEntity.status(HttpStatus.OK).body(registros);
    }

    @GetMapping(value = "/consultar/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter uma especialidade",
        description = "Obtém uma especialidade pelo ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Especialidade encontrada"),
        @ApiResponse(responseCode = "404", description = "Especialidade não encontrada", content = @Content())
    })
    public ResponseEntity<Especialidade> consultar(@PathVariable Long id) {
        var registro = servico.consultar(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(registro);
    }

    @PostMapping(
        value = "/inserir",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Cadastrar uma nova especialidade",
        description = "Cadastra uma nova especialidade no sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Especialidade cadastrada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Long> inserir(@RequestBody Especialidade objeto) {
        var registro = servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.getId());
    }

    @PutMapping(value = "/atualizar", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Atualizar uma especialidade",
        description = "Atualiza uma especialidade cadastrada no sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Especialidade atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Void> atualizar(@RequestBody Especialidade objeto) {
        servico.salvar(objeto);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/remover/{id}")
    @Operation(
        summary = "Remover uma especialidade",
        description = "Remove uma especialidade pelo ID.")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.remover(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
