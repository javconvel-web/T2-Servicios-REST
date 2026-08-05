package com.empresa.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Concurso;
import com.empresa.service.ConcursoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/rest/concurso")
@RequiredArgsConstructor
public class ConcursoController {

	private final ConcursoService concursoService;


	@GetMapping("/listaTodos")
	public List<Concurso> listaTodosConcursos() {
		return concursoService.listaTodos();
	}


	@GetMapping("/listaPorNombre/{nombre}")
	public List<Concurso> listaPorNombre(@PathVariable String nombre) {
		return concursoService.listaPorNombre(nombre);
	}


	@GetMapping("/listaPorEstado/{estado}")
	public List<Concurso> listaPorEstado(@PathVariable String estado) {
		return concursoService.listaPorEstado(estado);
	}



	@PostMapping("/insertaConcurso")
	public ResponseEntity<?> insertaConcurso(@RequestBody Concurso obj) {
		obj.setIdConcurso(0);
		Concurso objSalida = concursoService.insertaConcurso(obj);
		HashMap<String, Object> salida = new HashMap<>();
		salida.put("mensaje", "Registro exitoso con id: " + objSalida.getIdConcurso());
		return ResponseEntity.ok(salida);
	}


	@PutMapping("/actualizaConcurso")
	public ResponseEntity<?> actualizaConcurso(@RequestBody Concurso obj) {
		Concurso objSalida = concursoService.actualizaConcurso(obj);
		HashMap<String, Object> salida = new HashMap<>();
		salida.put("mensaje", "Actualización exitosa con id: " + objSalida.getIdConcurso());
		return ResponseEntity.ok(salida);
	}


	@DeleteMapping("/eliminaConcurso/{id}")
	public ResponseEntity<?> elimina(@PathVariable int id){
	    HashMap<String, Object> salida = new HashMap<>();
	    concursoService.eliminaConcurso(id);
	    salida.put("mensaje", "Concurso eliminado correctamente con id: " + id);
	    return ResponseEntity.ok(salida);
	}

}
