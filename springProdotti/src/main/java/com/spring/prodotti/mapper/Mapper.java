package com.spring.prodotti.mapper;

import com.spring.prodotti.dto.ProdottoDTO;
import com.spring.prodotti.entity.Prodotto;

public class Mapper {
	
	public static Prodotto daDTOaEntity(ProdottoDTO dto) {
		return new Prodotto(dto.getId(), dto.getDescrizione()); 
	}
	
	
	public static ProdottoDTO daEntityaDTO(Prodotto p) {
		return new ProdottoDTO(p.getId(), p.getDescrizione()); 
	}

}
