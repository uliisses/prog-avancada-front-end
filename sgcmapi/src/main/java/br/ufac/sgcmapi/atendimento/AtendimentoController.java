package br.ufac.sgcmapi.atendimento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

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
@RequestMapping("/atendimento")
@Tag(
    name = "Atendimento",
    description = "Endpoints para gerenciar atendimentos"
)
public class AtendimentoController {
    private final AtendimentoService servico;
    private final AtendimentoMapper mapper;

    public AtendimentoController(
            AtendimentoService servico,
            AtendimentoMapper mapper) {
        this.servico = servico;
        this.mapper = mapper;
    }

    @GetMapping(value = "/consultar", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter todos os atendimentos",
        description = "Obtém uma lista de atendimentos com opção de filtro e paginação."
    )
    public ResponseEntity<Page<AtendimentoDto>> consultar(
            @RequestParam(required = false) String termoBusca,
            @RequestParam(required = false) List<EStatus> status,
            @RequestParam(required = false, defaultValue = "true") boolean paginado,
            @SortDefault.SortDefaults({
                @SortDefault(sort = "data", direction = Sort.Direction.DESC),
                @SortDefault(sort = "hora", direction = Sort.Direction.ASC)
            })
            @ParameterObject Pageable paginacao) {
        if (!paginado) {
            paginacao = Pageable.unpaged(paginacao.getSort());
        }
        var registros = servico.consultar(termoBusca, status, paginacao);
        var dtos = registros.map(mapper::toDto);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    @GetMapping(value = "/consultar/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter um atendimento",
        description = "Obtém um atendimento pelo ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Atendimento encontrado"),
        @ApiResponse(responseCode = "404", description = "Atendimento não encontrado", content = @Content())
    })
    public ResponseEntity<AtendimentoDto> consultar(@PathVariable Long id) {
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
        summary = "Cadastrar um novo atendimento",
        description = "Cadastra um novo atendimento no sistema."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Atendimento cadastrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Long> inserir(@RequestBody @Validated({Default.class, Inserir.class}) AtendimentoDto objeto) {
        var objetoConvertido = mapper.toEntity(objeto);
        var registro = servico.salvar(objetoConvertido);
        return ResponseEntity.status(HttpStatus.CREATED).body(registro.getId());
    }

    @PutMapping(value = "/atualizar", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Atualizar um atendimento",
        description = "Atualiza um atendimento cadastrado no sistema."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Atendimento atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = RespostaErro.class)
        ))
    })
    public ResponseEntity<Void> atualizar(@RequestBody @Validated({Default.class, Atualizar.class}) AtendimentoDto objeto) {
        var objetoConvertido = mapper.toEntity(objeto);
        servico.salvar(objetoConvertido);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/remover/{id}")
    @Operation(
        summary = "Cancelar um atendimento",
        description = "Altera o status de um atendimento para CANCELADO."
    )
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        servico.cancelar(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping(value = "/status/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Atualizar o status de um atendimento",
        description = "Altera o status para o próximo valor de acordo com o fluxo de atendimento: AGENDADO > CONFIRMADO > CHEGADA > ATENDIMENTO > ENCERRADO."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Atendimento não encontrado", content = @Content())
    })
    public ResponseEntity<EStatus> atualizarStatus(@PathVariable Long id) {
        var registro = servico.atualizarStatus(id);
        if (registro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(registro.getStatus());
    }

    @GetMapping(value = "/horarios-ocupados-profissional", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter horários ocupados de um profissional",
        description = "Obtém os horários já ocupados de um profissional em uma determinada data."
    )
    public ResponseEntity<List<LocalTime>> consultarHorariosOcupadosProfissional(
            @RequestParam Long id,
            @RequestParam LocalDate data) {
        var horarios = servico.consultarHorariosOcupadosProfissional(id, data);
        return ResponseEntity.status(HttpStatus.OK).body(horarios);
    }

    @GetMapping(value = "/horarios-ocupados-paciente", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
        summary = "Obter horários ocupados de um paciente",
        description = "Obtém os horários já ocupados de um paciente em uma determinada data."
    )
    public ResponseEntity<List<LocalTime>> consultarHorariosOcupadosPaciente(
            @RequestParam Long id,
            @RequestParam LocalDate data) {
        var horarios = servico.consultarHorariosOcupadosPaciente(id, data);
        return ResponseEntity.status(HttpStatus.OK).body(horarios);
    }
}
