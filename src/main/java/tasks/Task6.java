package tasks;

import common.Area;
import common.Person;

import java.util.*;
import java.util.stream.Collectors;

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
    Map<Integer, String> areaNameIndex = areas.stream()
        .collect(Collectors.toMap(Area::getId, Area::getName));

    Set<String> result = new HashSet<>();

    for (Person person : persons) {
      Set<Integer> areaIds = personAreaIds.get(person.id());
      if (areaIds == null || areaIds.isEmpty()) {
        continue;
      }

      areaIds.stream()
          .map(areaNameIndex::get)
          .filter(Objects::nonNull)
          .map(areaName -> person.firstName() + " - " + areaName)
          .forEach(result::add);
    }

    return result;
  }
}
