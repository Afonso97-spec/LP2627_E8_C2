package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.HistoricoRegistosDTO;
import com.upt.lp.perdidosapi.entityDTOs.RegistoDTO;
import com.upt.lp.perdidosapi.service.RegistoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/registos")
@Tag(
        name = "Registos",
        description = "Objetos perdidos e encontrados."
)
public class RegistoController {

    private final RegistoService service;

    public RegistoController(RegistoService service) {

        this.service = service;
    }

    @Operation(
            summary = "Listar registos",
            description = "Devolve todos os registos. "
                    + "Quando não há registos, devolve uma lista vazia."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de registos.",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(
                            schema = @Schema(
                                    implementation = RegistoDTO.class
                            )
                    )
            )
    )
    @GetMapping
    public List<RegistoDTO> listar() {

        return service.listar();
    }

    @Operation(summary = "Consultar registo por ID")
    @ApiResponse(
            responseCode = "200",
            description = "Registo encontrado.",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            implementation = RegistoDTO.class
                    )
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Registo inexistente.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @GetMapping("/{id}")
    public RegistoDTO obter(
            @PathVariable("id") long id) {

        return service.obterRegisto(id);
    }

    @Operation(
            summary = "Consultar histórico de registos",
            description = "Ordena por data e hora decrescentes. "
                    + "Se não houver registos, devolve uma "
                    + "mensagem e uma lista vazia."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Histórico consultado.",
            useReturnTypeSchema = true
    )
    @GetMapping("/historico")
    public HistoricoRegistosDTO consultarHistorico() {

        return service.consultarHistorico();
    }

    @Operation(
            summary = "Criar registo",
            description = "O utilizador, a categoria e a "
                    + "subcategoria devem existir. "
                    + "A subcategoria deve pertencer à categoria indicada. "
                    + "A marca é opcional. Se for indicada, também deve existir."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Registo criado.",
            headers = @Header(
                    name = "Location",
                    description = "URL do novo registo",
                    schema = @Schema(type = "string")
            ),
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            implementation = RegistoDTO.class
                    )
            )
    )
    @ApiResponse(
            responseCode = "400",
            description = "Dados obrigatórios em falta ou "
                    + "subcategoria incompatível com a categoria.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "O utilizador, a categoria, a "
                    + "subcategoria ou a marca indicada não existe.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @PostMapping
    public ResponseEntity<RegistoDTO> criar(
            @RequestBody RegistoDTO dto) {

        RegistoDTO criado = service.criarRegisto(dto);

        URI localizacao =
                ServletUriComponentsBuilder
                        .fromCurrentRequestUri()
                        .path("/{id}")
                        .buildAndExpand(criado.id())
                        .toUri();

        return ResponseEntity
                .created(localizacao)
                .body(criado);
    }

    @Operation(
            summary = "Atualizar registo",
            description = "Envia os campos obrigatórios e "
                    + "mantém o utilizador que criou o registo."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Registo atualizado.",
            useReturnTypeSchema = true
    )
    @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos ou subcategoria incompatível.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "O utilizador indicado não é o autor do registo.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Registo ou entidade associada inexistente.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @PutMapping("/{id}")
    public RegistoDTO atualizar(
            @PathVariable("id") long id,
            @RequestBody RegistoDTO dto) {

        return service.atualizarDTO(id, dto);
    }

    /**
     * Confirma a recuperação de um objeto perdido
     * ou a devolução de um objeto encontrado.
     */
    @Operation(
            summary = "Confirmar a recuperação ou devolução "
                    + "de um objeto num registo próprio"
    )
    @PutMapping("/{id}/recuperado")
    public RegistoDTO recuperar(
            @PathVariable("id") long id) {

        return service.recuperar(id);
    }

    @Operation(
            summary = "Eliminar registo",
            description = "O parâmetro codigoFuncionario deve "
                    + "identificar um administrador existente."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Registo eliminado.",
            content = @Content
    )
    @ApiResponse(
            responseCode = "400",
            description = "Falta o código de funcionário "
                    + "ou o formato é inválido.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "Código de funcionário não registado.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Registo inexistente.",
            content = @Content(
                    schema = @Schema(type = "object")
            )
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable("id") long id) {

        service.eliminarRegisto(id);

        return ResponseEntity.noContent().build();
    }
}