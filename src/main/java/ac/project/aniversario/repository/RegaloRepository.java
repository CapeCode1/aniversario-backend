package ac.project.aniversario.repository;

import ac.project.aniversario.entity.Regalo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegaloRepository extends JpaRepository<Regalo, Long> {
}