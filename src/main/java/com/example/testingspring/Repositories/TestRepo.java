package com.example.testingspring.Repositories;

import com.example.testingspring.Entities.CheckEmbeddable;
import com.example.testingspring.Entities.Testdb;
import org.springframework.data.repository.CrudRepository;

public interface TestRepo extends CrudRepository<Testdb, Long> {

}
