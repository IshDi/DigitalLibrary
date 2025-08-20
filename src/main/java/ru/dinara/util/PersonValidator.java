package ru.dinara.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.dinara.dao.PersonDAO;
import ru.dinara.models.Person;
import ru.dinara.repositories.PeopleRepository;

import java.time.Year;

@Component
public class PersonValidator implements Validator {

    private final PeopleRepository peopleRepository;

    @Autowired
    public PersonValidator(PeopleRepository peopleRepository) {
        this.peopleRepository = peopleRepository;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Person.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Person person = (Person) target;
        int currentYear = Year.now().getValue();
        int yearOfBirth = person.getYearOfBirth();

        if (yearOfBirth < 1900) {
            errors.rejectValue("yearOfBirth", "", "Год рождения не может быть ранее 1900 года");
        } else if (yearOfBirth > currentYear) {
            errors.rejectValue("yearOfBirth", "", "Год рождения не может быть позже текущего года");
        }
    }
}
