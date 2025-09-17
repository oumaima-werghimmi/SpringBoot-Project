package projet.order.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.order.entities.Ordre;

public interface OrderRepository extends JpaRepository<Ordre,Long>{

}
