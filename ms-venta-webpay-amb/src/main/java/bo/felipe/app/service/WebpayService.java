package bo.felipe.app.service;

import bo.felipe.app.client.IWebpayFeign;
import bo.felipe.app.model.TransaccionRequest;
import bo.felipe.app.model.TransaccionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebpayService {

    // Creamos una instancia de la interfaz del Feign (webpay.)
    @Autowired
    IWebpayFeign iWebpayFeign;

    // Creamos una clase de tipo Transaccion (model/dto) que espera como argumentos una Transaccion.
    public TransaccionResponse iniciarTransaccion(TransaccionRequest transaccion){

        // Creamos las variables necesarias para los Headers.
        String apiKeyId = "597055555532";
        String apiKeySecret = "579B532A7440BB0C9079DED94D31EA1615BACEB56610332264630D42D0A36B1C";

        // Creamos el url+path, donde llamamos a la clase 'mencionada' en la interfaz y le asignamos los valores del Header.
        // El valor del Body viene desde los parámetros que pide la misma clase (transaccion).
        TransaccionResponse urlPath = iWebpayFeign.iniciarTransaccion(apiKeyId, apiKeySecret, transaccion);

        // Devolvemos el url + Headers.
        return urlPath;

    }

}

