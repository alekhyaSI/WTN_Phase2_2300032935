package com.wtn.marksservice;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.*;import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication @EnableDiscoveryClient public class MarksServiceApplication{public static void main(String[]a){SpringApplication.run(MarksServiceApplication.class,a);}}
