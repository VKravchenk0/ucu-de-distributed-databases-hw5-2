# Distributed databases homework 5. Cassandra.
Використовується клієнт з домашньої роботи №1

## 1. Попередні вимоги
- Встановлено Docker

## 2. Підготовка
### Запуск бек-енду
```bash
docker compose up --build
```

### Збираємо клієнт
```bash
cd client
./mvnw clean package
```

### Запуск клієнту
```bash
$ java -jar target/hw1-client-0.0.1-SNAPSHOT.jar <counter-type> <parallel-clients> <requests-per-client>
```
`counter-type` - тип лічильника. В поточному завданні може приймати тільки значення `cassandra`

### Завдання
```bash
java -jar target/hw1-client-0.0.1-SNAPSHOT.jar cassandra 10 10000
```


### Результати виконання
| Тип лічильника                        | Кількість клієнтів | Кількість запитів на клієнт   | Кінцеве значення  | Час виконання, сек    | Пропускна здатність, запитів/сек    |
| ------------                          | ---------          | -------------                 | -------------     | -------------         | -------------                       | 
| cassandra             | 10                  | 10000                         | 100000             | 20.310                   | 4923.74                             |
