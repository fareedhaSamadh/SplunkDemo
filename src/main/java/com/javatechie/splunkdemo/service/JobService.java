package com.javatechie.splunkdemo.service;

import com.javatechie.splunkdemo.dto.JobStatus;
import com.javatechie.splunkdemo.dto.Order;
import com.javatechie.splunkdemo.util.Mapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class JobService {

    Logger logger = LogManager.getLogger(JobService.class);

    public JobStatus process(Order order){
        logger.info("JobService : process request {} ", Mapper.mapToJsonString(order)) ;
        if(otherApiCalls()){
            return JobStatus.SUCCESS ;
        }
        else {
            return JobStatus.FAILED ;
        }
    }

    private boolean otherApiCalls(){
        return new Random().nextBoolean() ;
    }
}
