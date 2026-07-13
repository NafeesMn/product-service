package com.techie.microservices.product_service.dto;

/**
 * ProductRequest
 */
public record ProductRequest(String id, String name, String description, String price) {
}
