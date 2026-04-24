package com.spring.staticheCalcolo.mapper;

import com.spring.staticheCalcolo.dto.OperazioneMatematicheDTO;
import com.spring.staticheCalcolo.entity.OperazioneMatematica;


public class Mapper {
	
	public static OperazioneMatematica daDTOAEntity(OperazioneMatematicheDTO dto) {
		return new OperazioneMatematica(dto.getN1(), dto.getN2(), dto.getTipo()); 
	}; 
	
	public static OperazioneMatematicheDTO daEntityADTO(OperazioneMatematica op) {
		return new OperazioneMatematicheDTO(op.getN1(), op.getN2(), op.getTipo()); 
	}

}
