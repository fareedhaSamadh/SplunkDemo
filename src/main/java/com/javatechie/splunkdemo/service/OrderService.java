package com.javatechie.splunkdemo.service;

import com.javatechie.splunkdemo.dto.Order;
import com.javatechie.splunkdemo.util.Mapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.ArrayList;

@Service
public class OrderService {

    Logger logger = LogManager.getLogger(OrderService.class);


    private List<Order> orderList = new ArrayList<>() ;

    //add order
    public Order addOrder(Order order){
        logger.info("OrderService : addOrder execution started") ;
        logger.info("OrderService : addOrder Request Payload:::", Mapper.mapToJsonString(order) ) ;
        order.setOrderPlacedDate(new Date());
        order.setTransactionId(UUID.randomUUID().toString());
        orderList.add(order) ;
        logger.info("OrderService : addOrder execution Response Payload:::", Mapper.mapToJsonString(order)) ;
        logger.info("OrderService : addOrder execution ended") ;
        return order ;

    }

    //get all orders
    public List<Order> getOrders(){
        logger.info("OrderService : getOrders execution started") ;
            List<Order> list =null ;
            list = orderList ;
        logger.info("OrderService : getOrders execution Response Payload:::", Mapper.mapToJsonString(orderList)) ;
        logger.info("OrderService : getOrders execution ended") ;
            return list ;
    }

    //get Order by ID
    public Order getOrderById(int orderId){
        logger.info("OrderService : getOrderById execution started") ;
     Order order1 =   orderList.stream()
                .filter(order -> order.getId() == orderId)
                .findAny()
                .orElseThrow( () -> new RuntimeException("Order not found with id: " + orderId) ) ;
        logger.info("OrderService : getOrderById execution ended") ;
     return order1 ;

    }

}
