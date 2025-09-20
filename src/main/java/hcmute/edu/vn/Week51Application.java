package hcmute.edu.vn;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import hcmute.edu.vn.Service.IStorageService;
import hcmute.edu.vn.Service.implement.StorageProperties;

@SpringBootApplication
public class Week51Application {

	public static void main(String[] args) {
		SpringApplication.run(Week51Application.class, args);
	}

	@SpringBootApplication
	@EnableConfigurationProperties(StorageProperties.class) // thêm cấu hình storage
	public class SpringbootThymeleafApplication {
		public static void main(String[] args) {
			SpringApplication.run(SpringbootThymeleafApplication.class, args);
		}

		// thêm cấu hình storage
		@Bean
		CommandLineRunner init(IStorageService storageService) {
			return (args -> {
				storageService.init();
			});
		}
	}
}
