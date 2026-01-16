package com.calculator.calculator.repository;

import com.calculator.calculator.model.History;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HistoryRepository extends MongoRepository<History, String> {
}
