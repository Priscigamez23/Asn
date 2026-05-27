package sv.edu.udb.apicatedraasn.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sv.edu.udb.apicatedraasn.repository.domain.Estudiante;
import sv.edu.udb.apicatedraasn.services.EstudianteService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/estudiantes")
public class AlumnoController {
    private final EstudianteService estudianteService;

    public AlumnoController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<Estudiante> obtenerAlumnos(){
        return estudianteService.obtenerEstudiantes();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Estudiante crearAlumno(@RequestBody Estudiante estudiante){
        return estudianteService.registrarAlumno(estudiante);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarAlumno(@PathVariable("id") Long id){
        estudianteService.eliminarAlumno(id);
    }
}
