package nov27_Esercizio;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		
		mioCliente.ID = 57494;
		mioCliente.nuovo = true;
		mioCliente.totaleAcquisti2 = 0.0;
		mioCliente.totaleAcquisti1 = 239.56;
		mioCliente.stampaScheda();
	}

}
