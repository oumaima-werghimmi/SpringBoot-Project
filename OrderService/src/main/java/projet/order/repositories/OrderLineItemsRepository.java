package projet.order.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.order.entities.OrderLineItems;

public interface OrderLineItemsRepository  extends JpaRepository<OrderLineItems,Long>{

}
