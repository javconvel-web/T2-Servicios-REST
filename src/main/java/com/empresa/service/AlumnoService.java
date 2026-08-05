package com.empresa.service;

import java.time.LocalDate;
import java.util.List;

import com.empresa.entity.Alumno;

public interface AlumnoService {
	
	public abstract List<Alumno> listaTodos();
	public abstract List<Alumno> listaPorDni(String dni);
	public abstract List<Alumno> listaPorNombreIgual(String nombre);
	public abstract List<Alumno> listaPorNombreLike(String filtro);
	public abstract Alumno insertaAlumno(Alumno obj);
	public abstract Alumno actualizaAlumno(Alumno obj);
	public abstract void eliminaAlumno(int id);
	public abstract Alumno buscaAlumno(int id);
	
	
	public abstract List<Alumno> listaPorCorreoIgual(String correo);
	public abstract List<Alumno> listaPorRangoFechas(LocalDate inicio, LocalDate fin);
	public abstract List<Alumno> listaPorEstado(int estado);
	

}
