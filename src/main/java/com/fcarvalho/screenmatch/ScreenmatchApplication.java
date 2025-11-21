package com.fcarvalho.screenmatch;

import com.fcarvalho.screenmatch.service.ExerciseService;
import com.fcarvalho.screenmatch.service.SerieService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Hello World!");

		Scanner lecture = new Scanner(System.in);
		SerieService serieService = new SerieService();
		ExerciseService exerciseService = new ExerciseService();

		System.out.println("""
				> Choose one of the options to execute: 
				1) OMDB Services API
				2) Exercises
				""");
		System.out.printf(">> ");

		var serviceNumber = lecture.nextInt();
		if (serviceNumber == 1) {
			serieService.showMenu();
		} else if (serviceNumber == 2) {
			exerciseService.exercicio03();
			exerciseService.exercises04();
		} else {
			System.out.println("Opção inválida");
		}

	}
}
