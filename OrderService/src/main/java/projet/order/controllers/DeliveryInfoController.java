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

import projet.order.entities.DeliveryInfo;
import projet.order.services.DeliveryInfoService;

@RestController()
@RequestMapping("/delivery-info")
public class DeliveryInfoController {
	@Autowired 
	DeliveryInfoService service ;
	
	
	@GetMapping()
	List<DeliveryInfo> allDeliveryInfo(){
		return service.getDeliveryInfo();
	}
	@PostMapping()
	public DeliveryInfo createDeliveryInfo(@RequestBody DeliveryInfo o ) {
		return  service.createDeliveryInfo(o);
	     
	}
	
	@PutMapping("/{id}")
	public  DeliveryInfo updateDeliveryInfo(@RequestBody DeliveryInfo o ,@PathVariable  long id ) {
		o.setId(id);
	 return service.updateDelivery(o, id);
	}
	@DeleteMapping("/{id}")
	public void deleteDeliveryInfo(@PathVariable long id ) {
		service.deleteDelivery(id);
	}

}
