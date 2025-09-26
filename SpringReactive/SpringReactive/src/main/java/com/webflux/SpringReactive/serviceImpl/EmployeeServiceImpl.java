package com.webflux.SpringReactive.serviceImpl;

import com.webflux.SpringReactive.entity.Employee;
import com.webflux.SpringReactive.repository.EmployeeRepository;
import com.webflux.SpringReactive.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    //with the required args constructor we are able to achieve constructor based DI

    // list all employees
    @Override
    public Flux<Employee> getAll() {
        return repository.findAll();
    }

    // get one by id
    @Override
    public Mono<Employee> getById(Long id) {
        return repository.findById(id)
                .map(employee -> {
                    employee.setSalary(employee.getSalary() + 1000);
                    return employee;
                })
                .onErrorMap(e -> new RuntimeException(e.getMessage()));
    }

    public Mono<Void> delete(Long id) {
        repository.deleteById(id);
        return Mono.empty();
        //swichIfEmpty()
    }

    @Override
    // create/save employee
    public Mono<Employee> save(Employee employee) {
        // if id is null DB will auto-generate
        return repository.save(employee);
    }

    @Override
    // update: find existing, mutate, save
    public Mono<Employee> update(Long id, Employee update) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(update.getName().toUpperCase());
                    existing.setRole(update.getRole().toLowerCase());
                    existing.setSalary(update.getSalary());
                    return repository.save(existing);
                });
    }
    //here using flatmap to transform of data
}
