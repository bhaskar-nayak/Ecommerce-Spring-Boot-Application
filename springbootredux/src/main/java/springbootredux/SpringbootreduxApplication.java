package springbootredux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@ComponentScan(basePackages = {"com.springbootredux"})
@EntityScan(basePackages = {"com.springbootredux.model"})
@EnableTransactionManagement
@SpringBootApplication
public class SpringbootreduxApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootreduxApplication.class, args);
	}

}
