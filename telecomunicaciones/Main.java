package telecomunicaciones;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {

		ArrayList<Oferta> ofertas = new ArrayList<>();
		ofertas.add(new Celular(1, 15000.0, true, "Samsung", "Galaxy S21", 'N', 128, 8, true));
		ofertas.add(new Celular(2, 45000.0, true, "Apple", "iPhone 12", 'N', 256, 12, true));
		ofertas.add(new Celular(3, 12000.0, true, "Xiaomi", "Redmi Note 12 Pro", 'S', 128, 8, true));
		ofertas.add(new Celular(4, 8000.0, false, "Xiaomi", "Mi 11", 'B', 128, 8, false));
		ofertas.add(new InternetPlano(5, 1500.0, false, "Fibra basico", 450, false));
		ofertas.add(new InternetPlano(6, 2056.0, false, "Fibra Plus", 600, true));
		ofertas.add(new InternetPlano(7, 3500.0, true, "Fibra DGO", 550, true));
		ofertas.add(new PlanMovil(8, 660.0, false, "40 GB", 40, 900, 200));
		ofertas.add(new PlanMovil(9, 880.0, false, "70 GB", 70, 1000, 500));
		ofertas.add(new PlanMovil(10, 1500.0, true, "Entretenimiento", 250, 1500, 800));
		
		for (Oferta oferta : ofertas) {
			System.out.println(oferta.mostrarInfo());
		}


	}
}

