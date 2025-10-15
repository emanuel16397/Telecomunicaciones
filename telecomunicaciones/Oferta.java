package telecomunicaciones;


public class Oferta {

	private int id;
	private double price;
	private boolean aplicaPromo;

	
	public Oferta(int id, double price, boolean aplicaPromo) {
		this.id = id;
		this.price = price;
		this.aplicaPromo = aplicaPromo;
	}

	
	public int getId() {
		return id;
	}


	
	public void setId(int id) {
		this.id = id;
	}

	
	public double getPrice() {
		return price;
	}

	
	public void setPrice(double price) {
		this.price = price;
	}

	
	public boolean getAplicaPromo() {
		return aplicaPromo;
	}

	
	public void setAplicaPromo(boolean aplicaPromo) {
		this.aplicaPromo = aplicaPromo;
	}
	
	public String mostrarInfo() {
		return "ID: " + id + " Precio: " + price + " Aplica Promo: " + aplicaPromo;
	}
}