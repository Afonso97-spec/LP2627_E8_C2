package com.upt.lp.perdidosapi.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.upt.lp.perdidosapi.entity.Registo;
import java.util.List;

public interface RegistoRepository extends JpaRepository<Registo, Long>{
	List<Registo> findAllByOrderByDataDescHoraDesc(); 
	//procurar todos os registos da base de dados ordenados primeiro pela data (mais recente para a mais antiga) 
	//e, em caso de empate na data, pela hora (mais recente para a mais antiga).
}
