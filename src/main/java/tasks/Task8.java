package tasks;

import common.Person;
import common.PersonService;
import common.PersonWithResumes;
import common.Resume;

import java.util.*;
import java.util.stream.Collectors;

/*
  Еще один вариант задачи обогащения
  На вход имеем коллекцию персон
  Сервис умеет по personId искать их резюме (у каждой персоны может быть несколько резюме)
  На выходе хотим получить объекты с персоной и ее списком резюме
 */
public class Task8 {
  private final PersonService personService;

  public Task8(PersonService personService) {
    this.personService = personService;
  }

  public Set<PersonWithResumes> enrichPersonsWithResumes(Collection<Person> persons) {
    Set<PersonWithResumes> personWithResumes = new LinkedHashSet<>();

    List<Integer> allIds = persons.stream()
        .map(Person::id)
        .toList();
    Set<Resume> allResumes = personService.findResumes(allIds);

    persons.forEach(person -> {
      Set<Resume> personsResumes = allResumes.stream()
          .filter(resume -> resume.personId().equals(person.id()))
          .collect(Collectors.toSet());

      personWithResumes.add(new PersonWithResumes(person, personsResumes));
    });

    return personWithResumes;
  }
}
