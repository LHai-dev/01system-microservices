package co.istad.rathpanha.ecommerce.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "co.istad.rathpanha.ecommerce.payment.persistence")
@EntityScan(basePackages = "co.istad.rathpanha.ecommerce.payment.persistence")
@SpringBootApplication(scanBasePackages = {
    "co.istad.rathpanha.ecommerce.payment",
    "com.mptc.training.ecommerce.payment.messaging",
    "com.mptc.training.ecommerce.rocketmq.producer"
})
public class PaymentServiceApplication {
  static void main(String[] args) {
    SpringApplication.run(PaymentServiceApplication.class, args);
  }
}