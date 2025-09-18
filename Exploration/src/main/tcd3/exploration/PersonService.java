package tcd3.exploration;

import java.util.stream.*;

public class PersonService {
    private PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public void register(String name, int age) {
        if (name.isBlank()) throw new IllegalArgumentException("invalid name");
        if (age < 16) throw new IllegalArgumentException("person too young");
        Person p = new Person(name, age);
        repo.createPerson(p);
    }

    public double getAverageAge() {
        return repo.readAllPersons().collect(Collectors.averagingInt(p -> p.getAge()));
    }
}
