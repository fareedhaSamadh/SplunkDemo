package com.javatechie.splunkdemo;

import com.javatechie.splunkdemo.dto.JobStatus;
import com.javatechie.splunkdemo.dto.Order;
import com.javatechie.splunkdemo.service.JobService;
import com.javatechie.splunkdemo.service.OrderService;
import com.javatechie.splunkdemo.util.Mapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@SpringBootApplication
@RestController
@RequestMapping("/orders")
public class SplunkDemoApplication {

    Logger logger = LogManager.getLogger(SplunkDemoApplication.class);

    @Autowired
    private OrderService orderService;

    @Autowired
    private JobService jobService;

    @PostMapping("/saveOrder")
    public Order saveOrder(@RequestBody Order order){
        logger.info("Order Controller saveOrder request: {}", Mapper.mapToJsonString(order));
     //   logger.info("Order Controller saveOrder request", Mapper.mapToJsonString(order)) ;
        Order neworder = orderService.addOrder(order) ;
     //   logger.info("Order Controller saveOrder response", Mapper.mapToJsonString(neworder)) ;
        logger.info("Order Controller saveOrder response: {}", Mapper.mapToJsonString(neworder));
        return neworder;
    }

    @GetMapping("/getOrders")
    public List<Order> getOrders(){
        List<Order> orderList =  orderService.getOrders();
        logger.info("Order Controller getOrders response", Mapper.mapToJsonString(orderList)) ;
        return orderList;
    }

    @GetMapping("/getOrderById/{id}")
    public Order getOrderById(@PathVariable int id){
        logger.info("Order Controller getOrderById request", id) ;
        Order order = orderService.getOrderById(id);
        logger.info("Order Controller getOrderById response", Mapper.mapToJsonString(order)) ;
        return order;
    }

    @PostMapping("/job")
    public JobStatus processOrder(@RequestBody Order order){
        logger.info("Order Controller processOrder request: {}", Mapper.mapToJsonString(order)) ;
        JobStatus  jobStatus =  jobService.process(order) ;
        logger.info("Order Controller processOrder response: {}", Mapper.mapToJsonString(jobStatus)) ;
        return jobStatus;
    }


    public static void main(String[] args) {


        SpringApplication.run(SplunkDemoApplication.class, args);
    }

}
