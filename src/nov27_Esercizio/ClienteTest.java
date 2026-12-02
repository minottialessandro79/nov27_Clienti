package nov27_Esercizio;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		
		mioCliente.ID = 57494;
		mioCliente.nuovo = false; // quando vado a cambiare da false a true, mi fa vedere sia il tipo di cliente (nel caso di false, il cliente è preesistente. Nel caso di true, il cliente è nuovo) che lo scontrino.
		mioCliente.totaleAcquisti2 = 0.0; // scontrino nuovo cliente (nel caso che, su mioCliente.nuovo, sia true)
		mioCliente.totaleAcquisti1 = 239.56; // scontrino cliente preesistente (nel caso che, su mioCliente.nuovo, sia false)
		mioCliente.stampaScheda();
	}

}
