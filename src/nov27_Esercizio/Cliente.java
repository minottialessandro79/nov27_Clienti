package nov27_Esercizio;

public class Cliente {
	public int ID;
	public boolean nuovo;
	public double totaleAcquisti = 0.0;
	
	public void stampaScheda() {
		
		System.out.println("Scheda cliente");
		
		System.out.println("ID cliente: " + ID);
		
		if (totaleAcquisti == 0.0) {
			System.out.println("Tipo cliente: nuovo");
			System.out.println("Acquisti totali: " + totaleAcquisti + "€");
		} else if (totaleAcquisti > 0.0){
			System.out.println("Tipo cliente: preesistente");
			System.out.println("Acquisti totali: " + totaleAcquisti + "€");
		}
	}
}
