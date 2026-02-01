
public class CrmService {
    public CrmService() {
        super();
    }

    public void gravarCliente(String nome, String cep, String cidade, String estado) {
        // Lógica para salvar o cliente no CRM
        System.out.println("Cliente salvo no CRM: " + nome + ", " + cep + ", " + cidade + ", " + estado);
    }
}