package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/*
Задача 3
Отсортировать коллекцию сначала по фамилии, по имени (при равной фамилии), и по дате создания (при равных фамилии и имени)
 */
public class Task3 {

  public static List<Person> sort(Collection<Person> persons) {
    return persons.stream()
        .sorted( // возможно падать будет из-за null значений, поэтому решил добавить обработку null'ов
            Comparator.comparing(Person::secondName,
                    Comparator.nullsLast(String::compareTo))
                .thenComparing(Person::firstName,
                    Comparator.nullsLast(String::compareTo))
                .thenComparing(Person::createdAt,
                    Comparator.nullsLast(Comparator.naturalOrder()))
        )
        .toList();
  }
}
