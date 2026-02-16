package com.ezfillstack.data_pipeline;

import com.ezfillstack.data_pipeline.service.DataService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DataPipelineApplication {

	public static void main(String[] args) {
		SpringApplication.run(DataPipelineApplication.class, args);
	}

	@Bean
	CommandLineRunner run(DataService dataService) {
		return args -> {
			System.out.println("데이터 수집 시작...");
			dataService.fetchAndSaveData();
			System.out.println("데이터 수집 및 저장 완료!");
		};
	}
}
