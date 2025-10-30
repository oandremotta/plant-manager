package br.edu.infnet.andremottaapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AndremottaapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(AndremottaapiApplication.class, args);
	}

}
