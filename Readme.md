# Таблица умножения

Программа для генерации таблицы умножения с применением Enterprise-архитектуры и паттернов проектирования.

## Задача

Создать консольное приложение для вывода таблицы умножения размера N×N, где N вводится пользователем (диапазон 1..32).

## Архитектура проекта

### Структура пакетов
```
Multiplication_Table/
├── MultiplicationTable.java          # Точка входа
├── config/                           # Конфигурация
│   ├── TableConfig.java             # Настройки таблицы
│   └── RenderType.java              # Типы рендеринга
├── model/                            # Data Layer
│   └── TableData.java               # DTO для данных таблицы
├── input/                            # Input Layer
│   ├── InputReader.java             # Интерфейс чтения ввода
│   └── ConsoleInputReader.java      # Реализация для консоли
├── renderer/                         # Presentation Layer
│   ├── TableRendererInterface.java  # Интерфейс рендеринга
│   ├── ConsoleTableRenderer.java    # Консольный рендерер
│   └── HtmlTableRenderer.java       # HTML рендерер
├── factory/                          # Factory Layer
│   └── TableFactory.java            # Фабрика компонентов
└── exception/                        # Exception Handling
    └── InvalidTableSizeException.java # Custom exception
```

## Примененные паттерны проектирования

### 1. Factory Pattern
**Реализация:** `TableFactory`
- **Назначение:** Инкапсуляция логики создания объектов
- **Преимущества:** 
  - Скрытие сложности создания объектов
  - Централизованное управление зависимостями
  - Легкое добавление новых типов компонентов

```java
TableRenderer renderer = TableFactory.createRenderer(RenderType.CONSOLE);
InputReader reader = TableFactory.createInputReader();
```

### 2. Strategy Pattern
**Реализация:** `TableRendererInterface` + конкретные стратегии
- **Назначение:** Возможность выбора алгоритма рендеринга во время выполнения
- **Преимущества:**
  - Интерchangeable algorithms
  - Open/Closed Principle
  - Легкое тестирование

```java
// Можно легко переключиться на HTML рендеринг
TableRenderer renderer = TableFactory.createRenderer(RenderType.HTML);
```

### 3. Data Transfer Object (DTO)
**Реализация:** `TableData`
- **Назначение:** Контейнер для передачи данных между слоями
- **Преимущества:**
  - Инкапсуляция данных
  - Валидация при создании
  - Удобная передача сложных структур

### 4. Template Method Pattern (неявно)
**Реализация:** Общая структура в рендерерах
- **Назначение:** Шаблонный алгоритм с вариациями
- **Преимущества:**
  - Повторное использование кода
  - Единообразие структуры вывода

## SOLID принципы

### Single Responsibility Principle (SRP)
- `InputReader` - только чтение и валидация ввода
- `TableRenderer` - только отрисовка таблицы
- `TableData` - только хранение и генерация данных
- `TableFactory` - только создание объектов

### Open/Closed Principle (OCP)
- Можно добавить новые рендереры без изменения существующего кода
- Расширение функциональности через реализацию интерфейсов

### Liskov Substitution Principle (LSP)
- Все реализации `TableRendererInterface` взаимозаменяемы
- `ConsoleInputReader` может заменить `InputReader`

### Interface Segregation Principle (ISP)
- Маленькие, сфокусированные интерфейсы
- Клиенты зависят только от нужных методов

### Dependency Inversion Principle (DIP)
- `MultiplicationTable` зависит от абстракций, а не от реализаций
- Зависимости внедряются через Factory

## Архитектурные подходы

### 1. Layered Architecture
- **Presentation Layer:** Рендереры и main класс
- **Business Logic Layer:** `TableData` и бизнес-логика
- **Data Access Layer:** `InputReader`
- **Infrastructure Layer:** `TableFactory`

### 2. Dependency Injection
- Внедрение зависимостей через Factory pattern
- Loose coupling между компонентами
- Легкое мокирование для тестов

### 3. Configuration-driven Development
- `RenderType` и `TableConfig` управляют поведением
- Изменение функциональности без модификации кода

## Сборка и запуск

### Требования
- Java 17+
- Maven (опционально)

### Компиляция
```bash
javac MultiplicationTable.java config/* model/* input/* renderer/* factory/* exception/*
```

### Запуск
```bash
java MultiplicationTable
```

### Пример работы
```
Введите размер таблицы (1..32): 5
  | 1| 2| 3| 4| 5
--+--+--+--+--+--
1 | 1| 2| 3| 4| 5
--+--+--+--+--+--
2 | 2| 4| 6| 8|10
--+--+--+--+--+--
3 | 3| 6| 9|12|15
--+--+--+--+--+--
4 | 4| 8|12|16|20
--+--+--+--+--+--
5 | 5|10|15|20|25
--+--+--+--+--+--
```

## Расширение функциональности

### Добавление нового рендерера
1. Реализовать `TableRendererInterface`
2. Добавить новый тип в `RenderType`
3. Обновить `TableFactory.createRenderer()`

### Пример: JSON рендерер
```java
public class JsonTableRenderer implements TableRendererInterface {
    @Override
    public void render(TableData tableData) {
        // JSON логика
    }
}
```

## Тестирование

Архитектура обеспечивает легкое тестирование:
- Каждый компонент можно тестировать изолированно
- Интерфейсы позволяют создавать моки
- Factory pattern упрощает внедрение тестовых зависимостей

## Производительность

### Оптимизации
- **StringBuilder с pre-allocated capacity** для строк
- **Форматные строки создаются один раз** перед циклами
- **digitsCount() вместо String.valueOf()** для расчета ширины
- **Адаптивная ширина колонок** на основе размера таблицы

### Сложность
- **Время:** O(n²) - генерация таблицы
- **Память:** O(n²) - хранение данных таблицы

## Образовательная ценность

Проект демонстрирует:
- Применение паттернов GoF на практике
- SOLID принципы в реальном коде
- Enterprise-архитектуру для простой задачи
- Best practices производительности
- Exception handling и валидация ввода

---