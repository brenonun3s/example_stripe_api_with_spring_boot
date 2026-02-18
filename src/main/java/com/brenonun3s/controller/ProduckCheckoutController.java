package com.brenonun3s.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.brenonun3s.dto.ProductRequestDTO;
import com.brenonun3s.dto.StripeResponse;
import com.brenonun3s.service.StripService;

@RestController
@RequestMapping("/product/v1")
public class ProduckCheckoutController {
    
    @Autowired
    private StripService stripService;

    @PostMapping("checkout")
    public ResponseEntity<StripeResponse> checkoutProducts(@RequestBody ProductRequestDTO productRequestDTO){
        StripeResponse stripeResponse = stripService.checkoutProducts(productRequestDTO);
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(stripeResponse);
    }
}
