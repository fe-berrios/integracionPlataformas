package bo.felipe.app.client;

import bo.felipe.app.model.TransaccionRequest;
import bo.felipe.app.model.TransaccionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

// Anotación que 'crea' a la url base a la cual haremos la petición.
@FeignClient(name = "svc-webpay", url = "https://webpay3gint.transbank.cl")
public interface IWebpayFeign {

    // Especificamos a que path se dirige dentro de esta url base.
    @PostMapping(path = "/rswebpaytransaction/api/webpay/v1.2/transactions")

    // Se crea una variable del modelo (dto) el cual contiene toda la data para realizar la petición.
    // Incluido Headers y Body.
    TransaccionResponse iniciarTransaccion(@RequestHeader("Tbk-Api-Key-Id") String apiKeyId,
                                           @RequestHeader("Tbk-Api-Key-Secret") String apiKeySecret,
                                           @RequestBody TransaccionRequest transaccion);
}
