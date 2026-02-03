package ru.snoochx.task11.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.snoochx.task11.dto.Person;
import ru.snoochx.task11.dto.Message;
import ru.snoochx.task11.repository.PersonRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    private PersonRepository repository;

    public Iterable<Person> getAllPersons() {
        return repository.findAll();
    }

    public Optional<Person> getPerson(int id) {
        return repository.findById(id);
    }

    public Person addPerson(Person person) {
        return repository.save(person);
    }

    public Person updatePerson(int id, Person person) {
        person.setId(id);
        return repository.save(person);
    }

    public void deletePerson(int id) {
        repository.deleteById(id);
    }

    public Optional<Person> addMessageToPerson(int personId, Message message) {
        Optional<Person> personOpt = repository.findById(personId);
        if (personOpt.isEmpty()) return Optional.empty();

        Person person = personOpt.get();
        message.setTime(LocalDateTime.now());
        person.addMessage(message);
        return Optional.of(repository.save(person));
    }

    public boolean removeMessageFromPerson(int personId, int messageId) {
        Optional<Person> personOpt = repository.findById(personId);
        if (personOpt.isEmpty()) return false;

        Person person = personOpt.get();
        Message toRemove = person.getMessages().stream()
                .filter(m -> m.getId() == messageId)
                .findFirst()
                .orElse(null);
        if (toRemove == null) return false;

        person.removeMessage(toRemove);
        repository.save(person);
        return true;
    }
}
