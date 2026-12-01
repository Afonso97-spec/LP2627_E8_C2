package com.upt.lp.perdidosapi.service;

import java.util.List;



import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entity.Marca;
import com.upt.lp.perdidosapi.entity.Registo;
import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entity.Utilizador;
import com.upt.lp.perdidosapi.entityDTOs.RegistoDTO;
import com.upt.lp.perdidosapi.entityDTOs.HistoricoRegistosDTO;
import com.upt.lp.perdidosapi.mapper.RegistoMapper;
import com.upt.lp.perdidosapi.repository.AdministradorRepository;
import com.upt.lp.perdidosapi.repository.CategoriaRepository;
import com.upt.lp.perdidosapi.repository.MarcaRepository;
import com.upt.lp.perdidosapi.repository.RegistoRepository;
import com.upt.lp.perdidosapi.repository.SubcategoriaRepository;
import com.upt.lp.perdidosapi.repository.UtilizadorRepository;

@Service
@Transactional(readOnly=true)

public class RegistoService {
	
	private final RegistoRepository repository;
	private final AdministradorRepository administradorRepository;
	private final UtilizadorRepository utilizadorRepository;
    private final CategoriaRepository categoriaRepository;
    private final SubcategoriaRepository subcategoriaRepository;
    private final MarcaRepository marcaRepository;
	
    public RegistoService(RegistoRepository repository, AdministradorRepository administradorRepository,
                        UtilizadorRepository utilizadorRepository,
            				CategoriaRepository categoriaRepository, SubcategoriaRepository subcategoriaRepository,
            				MarcaRepository marcaRepository) {
    		
    	this.repository = repository;
        this.administradorRepository = administradorRepository;
    	this.utilizadorRepository = utilizadorRepository;
    	this.categoriaRepository = categoriaRepository;
    	this.subcategoriaRepository = subcategoriaRepository;
    	this.marcaRepository = marcaRepository;
	
    	
    }
    
    public List<RegistoDTO> listar(){
    	
    	return repository.findAll().stream().map(RegistoMapper::toDTO).toList();

    }
    
    public RegistoDTO obterRegisto(long id) {
    	return RegistoMapper.toDTO(procurarRegisto(id));

    }
    
    @Transactional
    public RegistoDTO criarRegisto(RegistoDTO dto) {
    	
    	validarRegisto(dto);
    	
    	Registo registo = RegistoMapper.toEntity(dto);
    	associarEntidades(registo,dto);
    	
    	return RegistoMapper.toDTO(repository.save(registo));
    	
    }
    //Tomás |
    //      v
    
    @Transactional //Garante que todas as operações feitas dentro deste método na base de dados funcionam como uma unidade indivisível.
    public RegistoDTO atualizarDTO(long id, RegistoDTO dto) {
        Registo registo = procurarRegisto(id); //Chama o método procurar registo que vai buscar o registo à base de dados pelo seu id
        validarRegisto(dto);

        if (!registo.getUtilizador().getCodigo().equals(dto.utilizadorId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Só pode alterar registos realizados por si.");
        }

        RegistoMapper.atualizarCampos(dto, registo);
        associarEntidades(registo, dto);

        Registo guardado = repository.save(registo);
        return RegistoMapper.toDTO(guardado);
    }
    
    public HistoricoRegistosDTO consultarHistorico() {
        List<RegistoDTO> registos = repository.findAllByOrderByDataDescHoraDesc()
                .stream() //Abre um fluxo de dados sobre a lista de entidades Registo vinda da base de dados.
                .map(RegistoMapper::toDTO)//Aplica o método toDTO a cada entidade da lista, convertendo-a num RegistoDTO
                .toList();//Recolhe todos os RegistoDTO convertidos numa lista

        String mensagem = "";

        if (registos.isEmpty()) {
            mensagem = "Não existem ocorrências registadas.";
        }

        return new HistoricoRegistosDTO(mensagem, registos);
    }
    
    @Transactional
    public void eliminarRegisto(long id, long codigoFuncionario) {
        if (!administradorRepository.existsById(codigoFuncionario)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Código de funcionário inválido.");
        }
    	
    	Registo registo = procurarRegisto(id);
    	repository.delete(registo);
    	
    }
    
    private Registo procurarRegisto(long id) {
    	
    	Registo registo = repository.findById(id).orElse(null);
    	
    	if(registo ==null ) {
    		
    		throw inexistente("Registo", id);
    		
    	}
    	
    	return registo;
    	
    }
    
    private void validarRegisto(RegistoDTO dto) {
        if (dto.utilizadorId() == null || dto.categoriaId() == null
                || dto.subcategoriaId() == null || dto.titulo() == null
                || dto.titulo().isBlank() || dto.descricao() == null
                || dto.descricao().isBlank() || dto.data() == null
                || dto.estado() == null) {
        	
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Os campos utilizadorId, categoriaId, subcategoriaId, titulo, "
                    + "descricao, data e estado são obrigatórios.");
        }
    }
    
    private void associarEntidades(Registo registo, RegistoDTO dto) {
    	
        Utilizador utilizador = utilizadorRepository.findById(dto.utilizadorId()).orElse(null);

        if (utilizador == null) {
        	
            throw inexistente("Utilizador", dto.utilizadorId());
            
        }

        Categoria categoria = categoriaRepository.findById(dto.categoriaId()).orElse(null);

        if (categoria == null) {
        	
            throw inexistente("Categoria", dto.categoriaId());
            
        }

        SubCategoria subcategoria = null;

        if (dto.subcategoriaId() != null) {
        	
        	subcategoria = subcategoriaRepository.findById(dto.subcategoriaId()).orElse(null);

            if (subcategoria == null) {
            	
                throw inexistente("Subcategoria", dto.subcategoriaId());
                
            }

            if (subcategoria.getCategoria().getId() != categoria.getId()) {
                throw new ResponseStatusException( HttpStatus.BAD_REQUEST,
                        "A subcategoria indicada não pertence à categoria escolhida.");
            }
        }

        Marca marca = null;

        if (dto.marcaId() != null) {
        	
            marca = marcaRepository.findById(dto.marcaId()).orElse(null);

            if (marca == null) {
            	
                throw inexistente("Marca", dto.marcaId());
            }
        }

        registo.setUtilizador(utilizador);
        registo.setCategoria(categoria);
        registo.setSubcategoria(subcategoria);
        registo.setMarca(marca);
        
    }
    
    private ResponseStatusException inexistente(String entidade, long id) {
        
    	return new ResponseStatusException(HttpStatus.NOT_FOUND,entidade + " inexistente: " + id);
    	
    }
    
}
