package ru.snoochx.task11.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.snoochx.task11.dto.Person;

@Repository
public interface PersonRepository extends CrudRepository<Person, Integer> {}
