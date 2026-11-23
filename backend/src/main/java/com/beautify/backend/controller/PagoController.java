package com.beautify.backend.controller;

import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "*")
public class PagoController {

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }

    @PostMapping("/crear-intento")
    public Map<String, String> crearIntentoPago(@RequestBody Map<String, Object> datos) throws Exception {
        @SuppressWarnings("UnnecessaryTemporaryOnConversionFromString")
        Long importe = Long.parseLong(datos.get("importe").toString());

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(importe)
                .setCurrency("eur")
                .build();

        PaymentIntent intent = PaymentIntent.create(params);

        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("clientSecret", intent.getClientSecret());
        respuesta.put("paymentIntentId", intent.getId());
        return respuesta;
    }
}