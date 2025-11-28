package com.mftplus.second.model.service;

import com.mftplus.second.model.entity.Person;
import com.mftplus.second.model.repository.PersonRepository;

public class PersonService implements GenericService<Person,String> {
    @Override
    public void register(Person person) {
        PersonRepository repo = new PersonRepository();
        repo.save(person);
    }

    @Override
    public void update(String s) {
        PersonRepository repo = new PersonRepository();
        repo.delete(s);
    }

    @Override
    public Person get(String s) {
        PersonRepository repo = new PersonRepository();
        return repo.get(s);
    }
}
