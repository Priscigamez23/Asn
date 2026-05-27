package sv.edu.udb.apicatedraasn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.udb.apicatedraasn.repository.domain.Estudiante;

public interface AlumnoRepository extends JpaRepository<Estudiante, Long> {
}
