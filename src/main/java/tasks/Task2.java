package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/*
Задача 2
На вход принимаются две коллекции объектов Person и величина limit
Необходимо объеденить обе коллекции
отсортировать персоны по дате создания и выдать первые limit штук.
 */
public class Task2 {

  public static List<Person> combineAndSortWithLimit(Collection<Person> persons1,
                                                     Collection<Person> persons2,
                                                     int limit) {
    List<Person> mergedPersons = new ArrayList<>();

    mergedPersons.addAll(persons1);
    mergedPersons.addAll(persons2);

    List<Person> result = mergedPersons.stream()
        .sorted((o1, o2) -> o1.createdAt().compareTo(o2.createdAt()))
        .limit(limit)
        .toList();

    return result;
  }
}
