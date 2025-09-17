package projet.order.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.order.entities.DeliveryInfo;
import projet.order.repositories.DeliveryInfoRepository;
@Service
public class DeliveryInfoService {
	@Autowired 
	DeliveryInfoRepository delivery ;
	
	public DeliveryInfo createDeliveryInfo(DeliveryInfo d) {
		return delivery.save(d);	}
	
	public boolean deleteDelivery(long id ) {
		delivery.deleteById(id);
		return true ;
	}
	
	public DeliveryInfo updateDelivery(DeliveryInfo d , long id ) {
		d.setId(id);
		delivery.save(d);
		return d;
	}
	public List<DeliveryInfo> getDeliveryInfo( ){
	  return 	delivery.findAll();
		
		
	}

}
