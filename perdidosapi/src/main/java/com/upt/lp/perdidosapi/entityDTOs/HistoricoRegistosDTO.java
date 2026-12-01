package com.upt.lp.perdidosapi.entityDTOs;

import java.util.List;

public record HistoricoRegistosDTO(
        String mensagem,//Um texto explicativo sobre o resultado da pesquisa
        List<RegistoDTO> registos//A coleção propriamente dita dos itens encontrados, onde cada item já está convertido no formato seguro
        
) {}