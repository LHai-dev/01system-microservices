package com.mptc.training.ecommerce.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan(basePackages = {"com.mptc.training.ecommerce.order.persistence"})
@EnableJpaRepositories(basePackages = {"com.mptc.training.ecommerce.order.persistence"})
@SpringBootApplication(scanBasePackages = {
        "com.mptc.training.ecommerce.order",
        "com.mptc.training.ecommerce.rocketmq.producer"
})
@EnableDiscoveryClient
public class OrderServiceApplication {

    static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
