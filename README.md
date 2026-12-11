# Лабораторная работа 4: Контракты equals, hashCode и HashMap

Условие: [`assignments/lab04-hash-table.md`](../assignments/lab04-hash-table.md).

Из корня репозитория запустите:

```bash
./mvnw -pl lab04 test
```

Windows PowerShell: `.\\mvnw.cmd -pl lab04 test`.

Основной код размещайте в `src/main/java/edu/course/lab04/`, тесты — в `src/test/java/edu/course/lab04/`. В начале каждого Java-файла укажите `package edu.course.lab04;`.

Модуль независим от остальных лабораторных. Если нужны модели из предыдущей работы, перенесите и при необходимости адаптируйте только нужные классы в этот модуль. Начальная успешная сборка не является выполнением задания: создайте реализацию и собственные тесты по условию.

## Решение

Вариант: Программная инженерия.

Логическое равенство:

| Класс | Поля в `equals`/`hashCode` |
|---|---|
| `Book` | `isbn` |
| `IssueId` | `projectCode`, `number` |

- `Book`, `IssueId`, `ProjectTask` неизменяемы (`final`-классы, `private final` поля, нет setter-ов).
- `IssueRegistry` использует `HashMap<IssueId, ProjectTask>` через композицию.
- Коллизия: `IssueId("Aa", 5)` и `IssueId("BB", 5)` имеют одинаковый `hashCode`, но не равны.
- Изменяемый ключ существует только в `MutableKeyExperimentTest`.
