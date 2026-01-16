package bo.felipe.app.controller;

import bo.felipe.app.model.TransaccionRequest;
import bo.felipe.app.model.TransaccionResponse;
import bo.felipe.app.service.WebpayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// RestController ya que vamos a hacer mapear peticiones.
@RestController
public class WebpayController {

    // Creamos una instancia del servicio Webpay.
    @Autowired
    WebpayService webpayService;

    // PostMapping declarando que tipo de petición será y a que path corresponde.
    @PostMapping("/transaccion")
    // Creamos la clase de tipo Transaccion la cual en los parámetros requiere de un body
    public TransaccionResponse iniciarTransaccion(@RequestBody TransaccionRequest transaccion){

        // Devolvemos el service con el body y el service ya tiene la url+path y Headers.
        return webpayService.iniciarTransaccion(transaccion);
    }
}
