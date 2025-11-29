package org.example.paymentgatewayapplication.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface Transaction extends MongoRepository<Transaction, String> {
}
