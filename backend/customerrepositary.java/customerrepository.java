package com.example.rechargebackend.repository;

import com.example.rechargebackend.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    List<Customer> findByPaymentStatus(String paymentStatus);
}
