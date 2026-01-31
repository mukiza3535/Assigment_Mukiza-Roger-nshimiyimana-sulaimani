package com.uok.multi_tier_caching;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MultiTierCachingApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultiTierCachingApplication.class, args);
	}

}
