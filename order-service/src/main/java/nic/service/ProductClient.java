package nic.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import nic.dto.ProductRespDTO;

@Service
public class ProductClient {

    private final RestTemplate restTemplate;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductRespDTO getProductName(String productId) {
        // Gateway route
        String url = "http://api-gateway-service:5001/api/v1/products/{productId}";
        return restTemplate.getForObject(url, ProductRespDTO.class, productId);
    }

    public void updateStock(String productId, int quantity) {
        // Placeholders must match method arguments
        String url = "http://api-gateway-service:5001/api/v1/products/{productId}/stock?stockQuantity={stockQuantity}";
        restTemplate.patchForObject(url, null, Void.class, productId, quantity);
    }

}
