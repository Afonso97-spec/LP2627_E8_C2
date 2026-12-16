package com.upt.lp.perdidosapi.mapper;

import com.upt.lp.perdidosapi.entity.Marca;
import com.upt.lp.perdidosapi.entity.Registo;
import com.upt.lp.perdidosapi.entityDTOs.MarcaDTO;
import com.upt.lp.perdidosapi.service.AutenticacaoService;

public class MarcaMapper {

    private MarcaMapper() {

    }

    /**
     * Converte uma entidade Marca num DTO,
     * respeitando as permissões da conta autenticada.
     *
     * @param marca entidade marca
     * @return marca convertida em DTO
     */
    public static MarcaDTO toDTO(Marca marca) {

        var conta = AutenticacaoService.atual();

        return new MarcaDTO(

                marca.getId(),

                marca.getNome(),

                marca.getRegistos()
                        .stream()
                        .filter(r ->

                                conta.administrador()

                                || r.getUtilizador()
                                    .getCodigo() == conta.codigo())

                        .map(Registo::getId)

                        .toList()
        );
    }

    /**
     * Converte um MarcaDTO numa entidade Marca.
     *
     * @param dto dados da marca
     * @return entidade marca
     */
    public static Marca toEntity(MarcaDTO dto) {

        Marca marca = new Marca();

        atualizarCampos(dto, marca);

        return marca;
    }

    /**
     * Atualiza os campos de uma marca.
     *
     * @param dto novos dados da marca
     * @param marca entidade a atualizar
     */
    public static void atualizarCampos(
            MarcaDTO dto,
            Marca marca) {

        marca.setNome(dto.nome().trim());
    }
}