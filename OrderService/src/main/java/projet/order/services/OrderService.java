package projet.order.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.order.entities.Ordre;
import projet.order.repositories.OrderRepository;

@Service 
public class OrderService {
	@Autowired 
	OrderRepository order;
	
	public Ordre createOrder (Ordre o) {
		order.save(o);
		return o ;
	}
	
	public boolean deleteOrder(long id) {
		order.deleteById(id);
		return true ;
	}
	
	public Ordre updateOrder(Ordre o , long id ) {
		o.setId(id);
		order.save(o);
		return o;
	}
	public List getOrder(){
		return order.findAll();
	}
	
   public  Ordre cancelOrder(Ordre o , long id ) {
	   o.setState("cancel");
	   o.setId(id);
	   order.save(o);
	   return o;
   }
}
