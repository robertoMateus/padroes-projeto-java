

import one.digitalinnovation.gof.facade.CrmService;
import one.digitalinnovation.gof.facade.CepApi;

public class Facade {
    public void migrarCliente(String nome, String cep) {
        CrmService crmService = new CrmService();
        
        String cidade = CepApi.getInstancia().recuperarCidade(cep);
        String estado = CepApi.getInstancia().recuperarEstado(cep);

        crmService.gravarCliente(nome, cep, cidade, estado);
    }
}
