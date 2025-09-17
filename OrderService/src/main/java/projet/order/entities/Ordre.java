package projet.order.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ordre implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	private String state;
	private long consumerId;
	private long restaurantId;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public long getConsumerId() {
		return consumerId;
	}

	public void setConsumerId(long consumerId) {
		this.consumerId = consumerId;
	}

	public long getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(long restaurantId) {
		this.restaurantId = restaurantId;
	}

//	@Override
//	public String toString() {
//		return "Order [id=" + id + ", state=" + state + ", consumerId=" + consumerId + ", restaurantId=" + restaurantId
//				+ "]";
//	}

	public Ordre(long id, String state, long consumerId, long restaurantId) {
		super();
		this.id = id;
		this.state = state;
		this.consumerId = consumerId;
		this.restaurantId = restaurantId;
	}

	public Ordre() {
		super();
		// TODO Auto-generated constructor stub
	}

}
