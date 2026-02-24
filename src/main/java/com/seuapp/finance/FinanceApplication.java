package com.seuapp.finance;

import com.seuapp.finance.model.Transaction;
import com.seuapp.finance.model.TransactionType;
import com.seuapp.finance.repository.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class FinanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(TransactionRepository repository) {
		return args -> {
			// Criando os dados para validar
			Transaction t1 = new Transaction();
			t1.setDescription("Mercado");
			t1.setValue(new BigDecimal("21.00"));
			t1.setDate(LocalDate.now());
			t1.setType(TransactionType.DESPESA);
			t1.setCategory("Alimentação");

			Transaction t2 = new Transaction();
			t2.setDescription("Roupa");
			t2.setValue(new BigDecimal("40.00"));
			t2.setDate(LocalDate.now());
			t2.setType(TransactionType.DESPESA);
			t2.setCategory("Vestuário");

			repository.save(t1);
			repository.save(t2);

			System.out.println(">>> Dados de teste (Mercado e Roupa) carregados!");
		};
	}
}