package nov27_Esercizio;

public class Cliente {
	public int ID;
	public boolean nuovo;
	public double totaleAcquisti1; // scontrino cliente preesistente
	public double totaleAcquisti2; // scontrino cliente nuovo
	
	public void stampaScheda() {
		
		System.out.println("Scheda cliente");
		
		System.out.println("ID cliente: " + ID);
		
		if (nuovo == true) {
			System.out.println("Tipo cliente: nuovo");
			System.out.println("Acquisti totali: " + totaleAcquisti2 + "€");
		} else if (nuovo == false){
			System.out.println("Tipo cliente: preesistente");
			System.out.println("Acquisti totali: " + totaleAcquisti1 + "€");
		}
	}
}
