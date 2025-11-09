package com.malachi.reactive_api.student;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface StudentRepository  extends ReactiveCrudRepository<Student, Integer> {
}
