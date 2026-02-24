package tasks;

import common.Person;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {

//  убрали переменную count, не требуется

  // Костыль, эластик всегда выдает в топе "фальшивую персону".
  // Конвертируем начиная со второй
  public List<String> getNames(List<Person> persons) {
    // перепишем стримом, чтобы было приятнее + читаемее
//    также не меняем исходные данные, чтобы другие методы получали исходный список
    return persons.stream()
        .skip(1) // пропустили фальш-персону
        .map(Person::firstName)
        .toList();
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    // если учитываем принцип DRY, то вызов getNames(persons) по хорошему можно и оставить,
//    но в целом можно и стримом от persons взять firstName, как в предыдущем методе
//
//    уникальные имена мы получим просто переводом в Set
    return new HashSet<>(getNames(persons));
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    return Stream.of(person.secondName(), person.firstName(), person.middleName())
        .filter(Objects::nonNull)
        .filter(s -> !s.isEmpty())
        .collect(Collectors.joining(" "));  // возможно речь про Collectors.joining(), но в презентации не нашел его
  }

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
//    перепишем стримом, создание мапы размером 1 вообще не понял для чего
    return persons.stream()
        .collect(Collectors.toMap( // собираем в мапу
            Person::id,
            this::convertPersonToString, // ссылаемся на метод в этом же классе на конвертацию в ФИО
            (oldValue, newValue) -> oldValue // код до этого игнорил дубликаты, теперь при дубликатах оставляем первое значение
        ));
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    Set<Person> personIndex = new HashSet<>(persons1); // сделали сэт из коллекции person1, чтобы выполнялось не за О(n^2), а за О(n)
    for (Person person : persons2) {
      if (personIndex.contains(person)) {
        return true;
      }
    }
    return false;
  }

  // Посчитать число четных чисел
  public long countEven(Stream<Integer> numbers) {
    return numbers. // переписали более простой конструкцией, без лишних переменных
        filter(n -> n % 2 == 0)
        .count(); // используем count() чтобы обойтись без инициализации лишней переменной
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString());

    /*
    set.toString() возвращает элементы в порядке хэшкода, часто отсортированным, поэтому снапшот и сэт совпадают
     */
  }
}
