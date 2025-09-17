package projet.order.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projet.order.entities.Ordre;
import projet.order.services.OrderService;

@RestController()
@RequestMapping("/order")
public class OrderController {
	@Autowired 
	OrderService service ;
	
//	@GetMapping("/{id}")
//	Ordre order(){
//		return service.getOrder();
//	}
	
	@GetMapping()
	List allOrders(){
		return service.getOrder();
	}
	@PostMapping()
	public Ordre createOrder(@RequestBody Ordre o ) {
		return  service.createOrder(o);
	     
	}
	
	@PutMapping("/{id}")
	public  Ordre updateOrder(@RequestBody Ordre o ,@PathVariable  long id ) {
		o.setId(id);
	 return service.updateOrder(o, id);
	}
	@DeleteMapping("/{id}")
	public void deleteOrder(@PathVariable long id ) {
		service.deleteOrder(id);
	}
	@PutMapping("/{stat}")
	public Ordre cancelOrder(@RequestBody Ordre o , @PathVariable long id) {
	 return 	service.cancelOrder(o, id);
	}

}
