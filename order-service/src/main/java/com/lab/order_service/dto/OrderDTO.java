package com.lab.order_service.dto;


import lombok.Data;

@Data
public class OrderDTO {
    private String productName;
    private int quantity;
    private double price;
    private String customerEmail;
}
