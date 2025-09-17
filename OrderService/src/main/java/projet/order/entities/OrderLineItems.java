package projet.order.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class OrderLineItems implements Serializable  {
	private static final long serialVersionUID = 1L;


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id ; 
	private  float quantite;
	private long idMenu ;
	private  long idOrder ;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public float getQuantite() {
		return quantite;
	}
	public void setQuantite(float quantite) {
		this.quantite = quantite;
	}
	public long getIdMenu() {
		return idMenu;
	}
	public void setIdMenu(long idMenu) {
		this.idMenu = idMenu;
	}
	public long getIdOrder() {
		return idOrder;
	}
	public void setIdOrder(long idOrder) {
		this.idOrder = idOrder;
	}
	@Override
	public String toString() {
		return "OrderLineItems [id=" + id + ", quantite=" + quantite + ", idMenu=" + idMenu + ", idOrder=" + idOrder
				+ "]";
	}
	public OrderLineItems(long id, float quantite, long idMenu, long idOrder) {
		super();
		this.id = id;
		this.quantite = quantite;
		this.idMenu = idMenu;
		this.idOrder = idOrder;
	}
	public OrderLineItems() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
