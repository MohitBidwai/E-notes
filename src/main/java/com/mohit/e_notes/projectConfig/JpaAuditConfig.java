package com.mohit.e_notes.projectConfig;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JpaAuditConfig  {

	 @Bean
	    public AuditorAware<Integer> auditorAware() {
	        return () -> Optional.of(1);
	    }

}
