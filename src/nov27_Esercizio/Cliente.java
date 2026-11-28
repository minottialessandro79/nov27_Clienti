package nov27_Esercizio;

public class Cliente {
	public int ID;
	public boolean nuovo;
	public double totaleAcquisti;
	
	public void stampaScheda() {
		
		System.out.println("Scheda cliente");
		
		System.out.println("ID cliente: " + ID);
		
		if (nuovo == true) {
			System.out.println("Tipo cliente: nuovo");
		} else {
			System.out.println("Tipo cliente: preesistente");
		}
		
		System.out.println("Totale acquisti: " + totaleAcquisti);
	}
}
