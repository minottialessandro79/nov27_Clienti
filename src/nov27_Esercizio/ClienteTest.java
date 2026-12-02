package nov27_Esercizio;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		
		mioCliente.ID = 57494;
		mioCliente.nuovo = true;
		mioCliente.totaleAcquisti = 235.9;
		
		mioCliente.stampaScheda();
	}

}
