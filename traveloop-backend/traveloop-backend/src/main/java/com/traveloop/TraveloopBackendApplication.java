//package com.traveloop;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class TraveloopBackendApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(TraveloopBackendApplication.class, args);
//	}
//}



package com.traveloop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.traveloop")
public class TraveloopBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TraveloopBackendApplication.class, args);
	}
}