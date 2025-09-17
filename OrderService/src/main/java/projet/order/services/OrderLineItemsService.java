package projet.order.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.order.entities.OrderLineItems;
import projet.order.repositories.OrderLineItemsRepository;

@Service
public class OrderLineItemsService {
	@Autowired 
	OrderLineItemsRepository orderItems;
	public OrderLineItems createOrderLineItems(OrderLineItems o) {
		orderItems.save(o);
		return o;
	}
	public boolean deleteOrderLineItems(long id ) {
		orderItems.deleteById(id);
		return true;
	}
	
	public OrderLineItems updateOrderLineItems(OrderLineItems o , long id ) {
		o.setId(id);
		orderItems.save(o);
		return o;
	}
	
	
	public List<OrderLineItems> getOrderLineItems(){
		return orderItems.findAll();
	}
	

}
