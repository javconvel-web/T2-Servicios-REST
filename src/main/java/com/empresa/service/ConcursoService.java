package com.empresa.service;

import java.util.List;

import com.empresa.entity.Concurso;

public interface ConcursoService {

	public abstract List<Concurso> listaTodos();
	public abstract Concurso insertaConcurso(Concurso obj);
	public abstract Concurso actualizaConcurso(Concurso obj);
	public abstract void eliminaConcurso(int id);

	public abstract List<Concurso> listaPorNombre(String nombre);
	public abstract List<Concurso> listaPorEstado(String estado);

}