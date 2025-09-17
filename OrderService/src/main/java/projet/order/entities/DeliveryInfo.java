package projet.order.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class DeliveryInfo implements Serializable  {
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private  String deliveryTime;
	private String deliveryAdresse;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getDeliveryTime() {
		return deliveryTime;
	}
	public void setDeliveryTime(String deliveryTime) {
		this.deliveryTime = deliveryTime;
	}
	public String getDeliveryAdresse() {
		return deliveryAdresse;
	}
	public void setDeliveryAdresse(String deliveryAdresse) {
		this.deliveryAdresse = deliveryAdresse;
	}
	@Override
	public String toString() {
		return "DeliveryInfo [id=" + id + ", deliveryTime=" + deliveryTime + ", deliveryAdresse=" + deliveryAdresse
				+ "]";
	}
	public DeliveryInfo(long id, String deliveryTime, String deliveryAdresse) {
		super();
		this.id = id;
		this.deliveryTime = deliveryTime;
		this.deliveryAdresse = deliveryAdresse;
	}
	public DeliveryInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
