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

import projet.order.entities.OrderLineItems;
import projet.order.services.OrderLineItemsService;

@RestController()
@RequestMapping("/orderLineItems")
public class OrderLineItemsController {
	@Autowired 
	OrderLineItemsService service ;
	
	
	@GetMapping()
	List<OrderLineItems> allOrderLineItems(){
		return service.getOrderLineItems();
	}
	@PostMapping()
	public OrderLineItems createOrderLineItems(@RequestBody OrderLineItems o ) {
		return  service.createOrderLineItems(o);
	     
	}
	
	@PutMapping("/{id}")
	public  OrderLineItems updateOrderLineItems(@RequestBody OrderLineItems o ,@PathVariable  long id ) {
		o.setId(id);
	 return service.updateOrderLineItems(o, id);
	}
	@DeleteMapping("/{id}")
	public void deleteOrderLineItems(@PathVariable long id ) {
		service.deleteOrderLineItems(id);
	}

}
