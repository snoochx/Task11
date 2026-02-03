package ru.snoochx.task11;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.snoochx.task11.dto.Person;
import ru.snoochx.task11.dto.Message;
import ru.snoochx.task11.repository.PersonRepository;
import ru.snoochx.task11.repository.MessageRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@SpringBootApplication
public class Task11Application {

    public static void main(String[] args) {
        SpringApplication.run(Task11Application.class, args);
    }

    @Bean
    CommandLineRunner initData(PersonRepository personRepository, MessageRepository messageRepository) {
        return args -> {

            Person p1 = new Person();
            p1.setFirstname("Василий");
            p1.setSurname("Викторович");
            p1.setLastname("Петрушин");
            p1.setBirthday(LocalDate.of(2001, 1, 1));
            p1.setMessages(new ArrayList<>());
            personRepository.save(p1);

            Person p2 = new Person();
            p2.setFirstname("Петр");
            p2.setSurname("Иванович");
            p2.setLastname("Васильев");
            p2.setBirthday(LocalDate.of(2002, 2, 2));
            p2.setMessages(new ArrayList<>());
            personRepository.save(p2);

            Message m1 = new Message();
            m1.setTitle("Приветствие");
            m1.setText("Это первое сообщение Василия");
            m1.setTime(LocalDateTime.now());
            m1.setPerson(p1);
            p1.addMessage(m1);
            messageRepository.save(m1);

            personRepository.save(p1);
        };
    }
}
