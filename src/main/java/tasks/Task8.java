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
    List<Integer> allIds = persons.stream()
        .map(Person::id)
        .toList();

    Map<Integer, Set<Resume>> resumesByPersonId = personService.findResumes(allIds)
        .stream()
        .collect(Collectors.groupingBy(
            Resume::personId,
            Collectors.toSet()
        ));

    Set<PersonWithResumes> result = new LinkedHashSet<>();
    persons.forEach(person -> {
      Set<Resume> resumes = resumesByPersonId.getOrDefault(person.id(), Set.of());
      result.add(new PersonWithResumes(person, resumes));
    });

    return result;
  }
}
