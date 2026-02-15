package com.springboot.learn;

import com.springboot.learn.serviceImpl.ChocolateFrosting;
import com.springboot.learn.serviceImpl.ChocolateSyrup;
import com.springboot.learn.serviceImpl.StrawberryFrosting;
import com.springboot.learn.serviceImpl.StrawberrySyrup;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnApplication implements CommandLineRunner {

	// create CakeBaker with correct types (Frosting, Syrup)
	private  CakeBaker cakeBaker1 =  new CakeBaker(new ChocolateFrosting(), new StrawberrySyrup());

	private CakeBaker cakeBaker2= new CakeBaker(new StrawberryFrosting(), new ChocolateSyrup());



	public static void main(String[] args) {
		SpringApplication.run(LearnApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cakeBaker1.bakeCake();
		cakeBaker2.bakeCake();
	}
}
