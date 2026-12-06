package com.mindhub.homebanking;

import com.mindhub.homebanking.models.Loan;
import com.mindhub.homebanking.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class HomebankingApplication {

	public static void main(String[] args) {
		SpringApplication.run(HomebankingApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(LoanRepository loanRepository) {
		return (args) -> {
			if (loanRepository.count() == 0) {
				Loan loan1 = new Loan("Hipotecario", 500000, Arrays.asList(6, 12, 24, 36, 48, 60));
				loanRepository.save(loan1);
				Loan loan2 = new Loan("Personal", 100000, Arrays.asList(6, 12, 24));
				loanRepository.save(loan2);
				Loan loan3 = new Loan("Automotriz", 300000, Arrays.asList(6, 12, 24, 36));
				loanRepository.save(loan3);
			}
		};
	}
}
