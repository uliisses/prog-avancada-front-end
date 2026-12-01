package br.ufac.sgcmapi.profissional;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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
import br.ufac.sgcmapi.validacao.grupos.Atualizar;
import br.ufac.sgcmapi.validacao.grupos.Inserir;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;

@RestController
@RequestMapping("/profissional")
@Tag(name = "Profissional", description = "Endpoints para gerenciar profissionais")
public class ProfissionalController {
    private final ProfissionalService servico;
    private final ProfissionalMapper mapper;

    public ProfissionalController(
            ProfissionalService servico,
            ProfissionalMapper mapper) {
        this.servico = servico;
        this.mapper = mapper;
    }

    @GetMapping(value = "/consultar", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter todos os profissionais",
        description = "Obtém uma lista de profissionais com opção de filtro e paginação."
    )
    public ResponseEntity<Page<ProfissionalDto>> consultar(
            @RequestParam(required = false) String termoBusca,
            @RequestParam(required = false, defaultValue = "true") boolean paginado,
            @SortDefault(sort = "nome", direction = Sort.Direction.ASC)
            @ParameterObject Pageable paginacao) {
        if (!paginado) {
            paginacao = Pageable.unpaged(paginacao.getSort());
        }
        var registros = servico.consultar(termoBusca, paginacao);
        var dtos = registros.map(mapper::toDto);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    @GetMapping(value = "/consultar/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter um profissional",
        description = "Obtém um profissional pelo ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Profissional encontrado"),
        @ApiResponse(responseCode = "404", description = "Profissional não encontrado", content = @Content())
    })
    public ResponseEntity<ProfissionalDto> consultar(@PathVariable Long id) {
        var registro = servico.consultar(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        var dto = mapper.toDto(registro);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping(
        value = "/inserir",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Cadastrar um novo profissional",
        description = "Cadastra um novo profissional no sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Profissional cadastrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Long> inserir(@RequestBody @Validated({Default.class, Inserir.class}) ProfissionalDto objeto) {
        var objetoConvertido = mapper.toEntity(objeto);
        var registro = servico.salvar(objetoConvertido);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.getId());
    }

    @PutMapping(value = "/atualizar", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Atualizar um profissional",
        description = "Atualiza um profissional cadastrado no sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Profissional atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Void> atualizar(@RequestBody @Validated({Default.class, Atualizar.class}) ProfissionalDto objeto) {
        var objetoConvertido = mapper.toEntity(objeto);
        servico.salvar(objetoConvertido);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/remover/{id}")
    @Operation(
        summary = "Remover um profissional",
        description = "Remove um profissional pelo ID.")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.remover(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
