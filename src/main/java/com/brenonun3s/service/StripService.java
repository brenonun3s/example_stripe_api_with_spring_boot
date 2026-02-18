package com.brenonun3s.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.brenonun3s.dto.ProductRequestDTO;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.param.checkout.SessionCreateParams;
import com.stripe.param.checkout.SessionCreateParams.Mode;
import com.stripe.model.checkout.Session;
import com.brenonun3s.dto.StripeResponse;


@Service
public class StripService {

    @Value("${stripe.secret.key}")
    private String secretKey;

    
    public StripeResponse checkoutProducts(ProductRequestDTO productRequest){
        Stripe.apiKey = secretKey;

        SessionCreateParams.LineItem.PriceData.ProductData productData =
                SessionCreateParams.LineItem.PriceData.ProductData.builder()
            .setName(productRequest.name()).build();

        SessionCreateParams.LineItem.PriceData priceData =
                SessionCreateParams.LineItem.PriceData.builder()
            .setCurrency(productRequest.currency() == null ? "BRL":productRequest.currency())
            .setUnitAmount(productRequest.amount())
            .setProductData(productData)
            .build();

        SessionCreateParams.LineItem lineItem = 
        SessionCreateParams.LineItem.builder()
            .setQuantity(productRequest.quantity())
            .setPriceData(priceData)
            .build();

        SessionCreateParams params = SessionCreateParams.builder()
            .setMode(Mode.PAYMENT)
            .setSuccessUrl("http://localhost:8080/sucess")
            .setCancelUrl("http://localhost:8080/cancel")
            .addLineItem(lineItem)
            .build();

        Session session;

        try {
            session = Session.create(params);
        } catch (StripeException ex) {
    throw new RuntimeException("Erro ao criar sessão Stripe", ex);
        }

    return StripeResponse.builder()
        .status("SUCESS")
        .message("Payment Session created")
        .sessionId(session.getId())
        .sessionUrl(session.getUrl())
        .build();
    }

}
