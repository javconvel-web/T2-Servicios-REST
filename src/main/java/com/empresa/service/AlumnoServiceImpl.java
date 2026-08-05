package com.empresa.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import com.empresa.entity.Alumno;
import com.empresa.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlumnoServiceImpl implements AlumnoService {

	private final AlumnoRepository repository;
	
	@Override
	public List<Alumno> listaTodos() {
		return repository.findAll();
	}

	@Override
	public List<Alumno> listaPorDni(String dni) {
		return repository.findByDni(dni);
	}

	@Override
	public List<Alumno> listaPorNombreIgual(String nombre) {
		return repository.listaPorNombreIgual(nombre);
	}

	@Override
	public List<Alumno> listaPorNombreLike(String filtro) {
		return repository.listaPorNombreLike(filtro);
	}

	@Override
	public Alumno insertaAlumno(Alumno obj) {
		return repository.save(obj);
	}

	@Override
	public Alumno actualizaAlumno(Alumno obj) {
		return repository.save(obj);
	}

	@Override
	public void eliminaAlumno(int id) {
		repository.deleteById(id);
	}

	@Override
	public Alumno buscaAlumno(int id) {
		return repository.findById(id).orElse(null);
	}
	
	@Override
	public List<Alumno> listaPorCorreoIgual(String correo) {
	    return repository.listaPorCorreoIgual(correo);
	}
	
	@Override
	public List<Alumno> listaPorRangoFechas(LocalDate inicio, LocalDate fin) {
	    return repository.listaPorRangoFechas(inicio, fin);
	}
	
	@Override
	public List<Alumno> listaPorEstado(int estado) {
	    return repository.findByEstado(estado);
	}
	
}