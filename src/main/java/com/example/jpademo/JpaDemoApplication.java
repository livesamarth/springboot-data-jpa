package com.example.jpademo;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.jpademo.dao.CountryRepository;
import com.example.jpademo.dao.PersonDAO;
import com.example.jpademo.dao.StateRepository;
import com.example.jpademo.entity.Country;
import com.example.jpademo.entity.Name;
import com.example.jpademo.entity.Person;
import com.example.jpademo.entity.State;

@SpringBootApplication
public class JpaDemoApplication {

	@Autowired
	private CountryRepository countryRepo;
	
	@Autowired
	private StateRepository stateRepo;
	
	public static void main(String[] args) {
		SpringApplication.run(JpaDemoApplication.class, args);
	}
	
//	@Bean
//	CommandLineRunner myRun(PersonDAO personRepo) {
//		return (args) -> {
//			System.out.println("Begin Run: " +personRepo);
//			Person person = new Person(new Name("FirstName", "LastName"), new Date());
//			personRepo.save(person);
//		};
//	}

//	@Bean
//	CommandLineRunner myRun2(PersonDAO personRepo) {
//		return (args) -> {
//			System.out.println("Begin Run2: " +personRepo);
//			System.out.println(personRepo.findAll());
//			System.out.println("****");
//			System.out.println(personRepo.findById(3));
//			
//		};
//	}
	
	@Bean
	CommandLineRunner myRun3() {
		return (args) -> {
//			Country country = new Country("Japan", "Tokyo", "Yen");
//			
//			State state1 = new State("Hokaido");
//			state1.setCountry(country);
//			State state2 = new State("Kanto");
//			state2.setCountry(country);
//			country.getStates().add(state1);
//			country.getStates().add(state2);
//			
//			countryRepo.save(country);
			
			System.out.println(countryRepo.findAll());
			System.out.println(stateRepo.findAll());
		};
	}
	
}
