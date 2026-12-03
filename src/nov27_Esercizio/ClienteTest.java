package nov27_Esercizio;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		
		mioCliente.ID = 57494;
		mioCliente.nuovoCliente = false;
		mioCliente.totaleAcquisti = 245.67;
		
		mioCliente.stampaScheda();
	}

}
