package tp1.app_burnout.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tp1.app_burnout.entities.Pregunta;

@Repository
public interface IPreguntaRepository extends JpaRepository<Pregunta, Integer> {
}
