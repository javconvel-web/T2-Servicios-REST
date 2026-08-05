package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.Concurso;

public interface ConcursoRepository extends JpaRepository<Concurso, Integer> {


	// Listar por nombre usando JPQL
	@Query("select c from Concurso c where c.nombre = :nombre")
	public List<Concurso> listaPorNombre(@Param("nombre") String nombre);


	// Listar por estado usando Query Method
	public List<Concurso> findByEstado(String estado);

}