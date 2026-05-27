package sv.edu.udb.apicatedraasn.services;


import org.springframework.stereotype.Service;
import sv.edu.udb.apicatedraasn.repository.AlumnoRepository;
import sv.edu.udb.apicatedraasn.repository.domain.Estudiante;

import java.util.List;

@Service
public class EstudianteService {

    private final AlumnoRepository alumnoRepository;

    public EstudianteService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public List<Estudiante> obtenerEstudiantes() {
        return alumnoRepository.findAll();
    }

    public Estudiante registrarAlumno(Estudiante estudiante) {
        return alumnoRepository.save(estudiante);
    }

    public void eliminarAlumno(Long id) {
        alumnoRepository.deleteById(id);
    }
}
