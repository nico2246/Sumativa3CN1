package com.example.kafka_monitoring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class KafkaMonitoringApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaMonitoringApplication.class, args);
	}
}
