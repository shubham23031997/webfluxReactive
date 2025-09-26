package com.webflux.SpringReactive.repository;

import com.webflux.SpringReactive.entity.Employee;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface EmployeeRepository extends R2dbcRepository<Employee, Long> {
    // we can use ReactiveCrudRepository /don't have pagination feature in these repository
    // sample custom finder (returns 0..1 result)
    Mono<Employee> findByName(String name);
}
