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

import com.empresa.entity.Alumno;
import com.empresa.service.AlumnoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/rest/alumno")
@RequiredArgsConstructor
public class AlumnoController {

	private final AlumnoService alumnoService;
	
	@GetMapping("/listaTodos")
	public List<Alumno> listaTodosAlumnos(){
		return alumnoService.listaTodos();
	}
	
	@GetMapping("/listaPorDni/{dni}")
	public List<Alumno> listaPorDni(@PathVariable String dni){
		return alumnoService.listaPorDni(dni);
	}
	
	@GetMapping("/listaPorNombreIgual/{nombre}")
	public List<Alumno> listaPorNombreIgual(@PathVariable String nombre){
		return alumnoService.listaPorNombreIgual(nombre);
	}
	
	@GetMapping("/listaPorNombreLike/{filtro}")
	public List<Alumno> listaPorNombreLike(@PathVariable String filtro){
		return alumnoService.listaPorNombreLike(filtro);
	}
	
	@GetMapping("/listaPorCorreoIgual/{correo}")
	public List<Alumno> listaPorCorreoIgual(@PathVariable String correo){
		return alumnoService.listaPorCorreoIgual(correo);
	}
	
	@GetMapping("/listaPorRangoFechas/{inicio}/{fin}")
	public List<Alumno> listaPorRangoFechas(@PathVariable String inicio, @PathVariable String fin){
		return alumnoService.listaPorRangoFechas(java.time.LocalDate.parse(inicio), java.time.LocalDate.parse(fin));
	}
	
	@GetMapping("/listaPorEstado/{estado}")
	public List<Alumno> listaPorEstado(@PathVariable int estado){
		return alumnoService.listaPorEstado(estado);
	}
	
	@PostMapping("/insertaAlumno")
	public ResponseEntity<?> insertaAlumno(@RequestBody Alumno obj) {
		obj.setIdAlumno(0);
		Alumno objSalida = alumnoService.insertaAlumno(obj);
		HashMap<String, Object> salida = new HashMap<>();
		salida.put("mensaje", "Registro exitoso con id: " + objSalida.getIdAlumno());
		return ResponseEntity.ok(salida);
	}
	
	@PutMapping("/actualizaAlumno")
	public ResponseEntity<?> actualizaAlumno(@RequestBody Alumno obj) {
		Alumno objSalida = alumnoService.actualizaAlumno(obj);
		HashMap<String, Object> salida = new HashMap<>();
		salida.put("mensaje", "Actualización exitosa con id: " + objSalida.getIdAlumno());
		return ResponseEntity.ok(salida);
	}
	
	@DeleteMapping("/eliminaAlumno/{id}")
	public ResponseEntity<?> elimina(@PathVariable int id){
	    HashMap<String, Object> salida = new HashMap<>();
	    if (alumnoService.buscaAlumno(id) == null) {
	        salida.put("mensaje", "No existe el alumno con id: " + id);
	        return ResponseEntity.ok(salida);
	    }else {
	    	alumnoService.eliminaAlumno(id);
	    	if (alumnoService.buscaAlumno(id) == null) {
	    		salida.put("mensaje", "Alumno con id: " + id + " eliminado correctamente");		
	    	}
	    }
	    return ResponseEntity.ok(salida);
	}
}