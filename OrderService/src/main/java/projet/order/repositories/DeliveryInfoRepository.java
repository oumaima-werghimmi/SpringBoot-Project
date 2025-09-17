package projet.order.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.order.entities.DeliveryInfo;

public interface DeliveryInfoRepository  extends JpaRepository<DeliveryInfo,Long>{

}
