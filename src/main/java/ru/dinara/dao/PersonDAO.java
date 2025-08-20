package ru.dinara.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.dinara.models.Book;
import ru.dinara.models.Person;

import java.util.List;
import java.util.Optional;

public class PersonDAO {
    //private final JdbcTemplate jdbcTemplate;

    //@Autowired
    //public PersonDAO(JdbcTemplate jdbcTemplate) {
    //    this.jdbcTemplate = jdbcTemplate;
    //}

    //public List<Person> index() {
    //    return jdbcTemplate.query("SELECT * FROM Person", new BeanPropertyRowMapper<>(Person.class));
    //}

    //public Person show(int id) {
    //    return jdbcTemplate.query("SELECT * FROM Person WHERE id=?",
    //                    new Object[]{id},
    //                    new BeanPropertyRowMapper<>(Person.class))
    //            .stream().findAny().orElse(null);
    //}

    //public void save(Person person) {
    //    jdbcTemplate.update("INSERT INTO Person(surname, name, patronymic, yearOfBirth) VALUES (?, ?, ?, ?)",
    //            person.getSurname(), person.getName(), person.getPatronymic(), person.getYearOfBirth());
    //}

    //public void update(int id, Person person) {
    //    jdbcTemplate.update("UPDATE Person SET surname=?, name=?, patronymic=?, yearOfBirth=? WHERE id=?",
    //            person.getSurname(), person.getName(), person.getPatronymic(), person.getYearOfBirth(), id);
    //}

    //public void delete(int id) {
    //    jdbcTemplate.update("DELETE FROM Person WHERE id=?", id);
    //}

    //public List<Book> getBooksByPersonId(int id) {
    //    return jdbcTemplate.query("SELECT * FROM Book WHERE person_id = ?", new Object[]{id},
    //            new BeanPropertyRowMapper<>(Book.class));
    //}
}
