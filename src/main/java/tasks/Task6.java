package tasks;

import common.Area;
import common.Person;

import java.util.*;

/*
Имеются
- коллекция персон Collection<Person>
- словарь Map<Integer, Set<Integer>>, сопоставляющий каждой персоне множество id регионов
- коллекция всех регионов Collection<Area>
На выходе хочется получить множество строк вида "Имя - регион". Если у персон регионов несколько, таких строк так же будет несколько
 */
public class Task6 {

  public static Set<String> getPersonDescriptions(Collection<Person> persons,
                                                  Map<Integer, Set<Integer>> personAreaIds,
                                                  Collection<Area> areas) {
    Set<String> result = new HashSet<>();

    for (Person person : persons) {
      Set<Integer> areaIds = personAreaIds.get(person.id());

      List<String> areasNames = areaIds.stream()
          .map(id -> areas.stream()
              .filter(area -> area.getId().equals(id))
              .findFirst()
              .map(Area::getName)
              .orElse(""))
          .toList();


      List<String> merged = areasNames.stream()
          .map(areaName -> person.firstName() + " - " + areaName)
          .toList();

      result.addAll(merged);
    }

    return result;
  }
}
