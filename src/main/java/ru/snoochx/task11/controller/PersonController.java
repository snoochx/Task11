package ru.snoochx.task11.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.snoochx.task11.dto.Person;
import ru.snoochx.task11.dto.Message;
import ru.snoochx.task11.service.PersonService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonService service;

    @GetMapping
    public Iterable<Person> getAll() {
        return service.getAllPersons();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> get(@PathVariable int id) {
        return service.getPerson(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Person add(@RequestBody Person person) {
        return service.addPerson(person);
    }

    @PutMapping("/{id}")
    public Person update(@PathVariable int id, @RequestBody Person person) {
        return service.updatePerson(id, person);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deletePerson(id);
    }

    // Messages для пользователя
    @GetMapping("/{p_id}/message")
    public ResponseEntity<List<Message>> getMessages(@PathVariable int p_id) {
        return service.getPerson(p_id)
                .map(person -> ResponseEntity.ok(person.getMessages()))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{p_id}/message/{m_id}")
    public ResponseEntity<Message> getMessage(@PathVariable int p_id, @PathVariable int m_id) {
        return service.getPerson(p_id)
                .flatMap(person -> person.getMessages().stream().filter(m -> m.getId() == m_id).findFirst())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{p_id}/message")
    public ResponseEntity<Person> addMessage(@PathVariable int p_id, @RequestBody Message message) {
        Optional<Person> result = service.addMessageToPerson(p_id, message);
        return result.map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.BAD_REQUEST).build());
    }

    @DeleteMapping("/{p_id}/message/{m_id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable int p_id, @PathVariable int m_id) {
        boolean deleted = service.removeMessageFromPerson(p_id, m_id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
