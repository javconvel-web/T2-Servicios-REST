package com.empresa.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.empresa.entity.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Integer>{

	// Aplicando Query Methods
	public abstract List<Alumno> findByDni(String dni);

	//Aplicando JPQL
	@Query("SELECT a FROM Alumno a WHERE a.nombre = :paramNombre")
	public abstract List<Alumno> listaPorNombreIgual(String paramNombre);
	
	//Aplicando JPQL
	@Query("SELECT a FROM Alumno a WHERE a.nombre LIKE %:paramFiltro%")
	public abstract List<Alumno> listaPorNombreLike(String paramFiltro);
	
	
	@Query("SELECT a FROM Alumno a WHERE a.correo = :correo")
	public abstract List<Alumno> listaPorCorreoIgual(String correo);
	
	@Query("SELECT a FROM Alumno a WHERE a.fechaNacimiento BETWEEN :inicio AND :fin")
	public abstract List<Alumno> listaPorRangoFechas(LocalDate inicio, LocalDate fin);
	
	public abstract List<Alumno> findByEstado(int estado);
	
	
	
}