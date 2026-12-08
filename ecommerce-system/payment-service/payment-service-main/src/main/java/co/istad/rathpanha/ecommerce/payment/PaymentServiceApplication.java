package co.istad.rathpanha.ecommerce.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "com.mptc.training.ecommerce.payment.persistence")
@EntityScan(basePackages = "com.mptc.training.ecommerce.payment.persistence")
@SpringBootApplication(scanBasePackages = "com.mptc.training.ecommerce.payment")
public class PaymentServiceApplication {
  static void main(String[] args) {
    SpringApplication.run(PaymentServiceApplication.class, args);
  }
}