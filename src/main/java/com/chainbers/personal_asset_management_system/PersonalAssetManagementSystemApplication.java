package com.chainbers.personal_asset_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PersonalAssetManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PersonalAssetManagementSystemApplication.class, args);
	}

}
