package com.empresa.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.empresa.entity.Concurso;
import com.empresa.repository.ConcursoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConcursoServiceImpl implements ConcursoService {

	private final ConcursoRepository repository;


	@Override
	public List<Concurso> listaTodos() {
		return repository.findAll();
	}


	@Override
	public Concurso insertaConcurso(Concurso obj) {
		return repository.save(obj);
	}


	@Override
	public Concurso actualizaConcurso(Concurso obj) {
		return repository.save(obj);
	}


	@Override
	public void eliminaConcurso(int id) {
		repository.deleteById(id);
	}


	@Override
	public List<Concurso> listaPorNombre(String nombre) {
		return repository.listaPorNombre(nombre);
	}


	@Override
	public List<Concurso> listaPorEstado(String estado) {
		return repository.findByEstado(estado);
	}

}
