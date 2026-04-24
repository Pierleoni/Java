package com.spring.universita.mapper;

import com.spring.universita.dto.StudenteDTO;

import com.spring.universita.entity.Studente;

public class Mapper {
	public static Studente daStudenteDTOAStudente(StudenteDTO dto) {
		return new Studente(dto.getMatricola(), dto.getNome(), dto.getCognome(), dto.getIndirizzo(), dto.getAnnoNascita(), dto.getAnnoImm()); 
	} 

	public static StudenteDTO daStudenteAStudenteDto(Studente s) {
		return new StudenteDTO(s.getMatricola(), s.getNome(), s.getCognome(), s.getIndirizzo(), s.getAnnoNascita(), s.getAnnoImm()); 
	}
}
