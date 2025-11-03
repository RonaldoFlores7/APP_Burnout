package tp1.app_burnout.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tp1.app_burnout.entities.Recomendacion_cuestionario;

@Repository
public interface IRecomendacion_cuestionarioRepository extends JpaRepository<Recomendacion_cuestionario, Integer> {
}
