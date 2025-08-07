package com.javatechie.splunkdemo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {


    private int id;
    private String name;
    private double price;
    private int quantity;
    private String transactionId;
    private Date orderPlacedDate ;


}
