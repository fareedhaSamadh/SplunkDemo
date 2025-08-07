package com.javatechie.splunkdemo.dto;

import lombok.Getter;

@Getter
public enum JobStatus {

    SUCCESS , FAILED ;

    private String name ;
}
