package com.book_network;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import com.book_network.auth.AuthenticationController;
import com.book_network.role.Role;
import com.book_network.role.RoleRepository;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class BookNetworkApiApplication {

    private final AuthenticationController authenticationController;

    BookNetworkApiApplication(AuthenticationController authenticationController) {
        this.authenticationController = authenticationController;
    }

	public static void main(String[] args) {
		SpringApplication.run(BookNetworkApiApplication.class, args);
	}

		@Bean
		public CommandLineRunner runner(RoleRepository roleRepository){
			return args->{
					if(roleRepository.findByName("USER").isEmpty()){
						roleRepository.save(
							Role.builder().name("USER").build()
						);
					}
			};
			
		}
	}


