package com.springboot_demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.springboot_demo.repository.BankRepository;
import com.springboot_demo.service.BankService;

@SpringBootApplication
public class SpringJdbcTransactionalApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringJdbcTransactionalApplication.class, args);
	}
	
	@Bean
    CommandLineRunner run(BankService bankService, BankRepository bankRepository) {
        return args ->{
			System.out.println("\n ==== BEFORE ====");
			printAll(bankRepository);
			
			//success
			try {
				bankService.transfer(1,2,200,false);
			}
			catch(Exception e) {
				System.out.println("Success call Exception : "+e.getMessage());
			}
			 System.out.println("\n=== AFTER SUCCESS ===");
	            printAll(bankRepository);
	            
	        //Failure
	            try {
	                bankService.transfer(1, 2, 300, true); // failAfterDebit = true
	            } catch (Exception e) {
	                System.out.println("FAIL call exception: " + e.getMessage());
	            }

	            System.out.println("\n=== AFTER FAILURE (rollback expected) ===");
	            printAll(bankRepository);
	            System.out.println("\nOpen H2 Console: http://localhost:8081/h2-console");
	            System.out.println("JDBC URL: jdbc:h2:mem:txdb");
//	            System.out.println("JDBC URL: jdbc:h2:~/test");
	            
        };
	}

	private void printAll(BankRepository repo) {
		System.out.println("Accounts : ");
		repo.getAllAccounts().forEach(System.out::println);

		System.out.println("Audit Logs : ");
		repo.getAllAudits().forEach(System.out::println);
	}

}