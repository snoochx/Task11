package ru.snoochx.task11.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.snoochx.task11.dto.Message;
import ru.snoochx.task11.repository.MessageRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    @Autowired
    private MessageRepository repository;

    public List<Message> getAll() {
        return (List<Message>) repository.findAll();
    }

    public Optional<Message> get(int id) {
        return repository.findById(id);
    }

    public Message add(Message message) {
        return repository.save(message);
    }

    public Message update(int id, Message message) {
        message.setId(id);
        return repository.save(message);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}
