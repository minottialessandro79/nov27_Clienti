package nov27_Esercizio;

public class Cliente {
	public int ID;
	public boolean nuovoCliente;
	public double totaleAcquisti = 0.0;
	
	public void stampaScheda() {
		
		System.out.println("Scheda cliente");
		
		System.out.println("ID cliente: " + ID);
		
		if (nuovoCliente) {
			System.out.println("Tipo cliente: Nuovo");
		} else {
			System.out.println("Tipo cliente: Preesistente");
		}
		System.out.println("Totale acquisti: " + totaleAcquisti);
	}
}
