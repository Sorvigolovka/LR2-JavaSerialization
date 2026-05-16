# LR2 - Java Serialization

Лабораторна робота №2 з дисципліни "Крос-платформне програмування"

**Студент:** Норов Ілля, група КБ-22  
**Університет:** ХНУ ім. В.Н. Каразіна

## Предметна область
Система обліку бібліотеки: Author, Book, Reader, Bookshelf, Rental, Library.

## Стратегії серіалізації

| Пакет | Стратегія |
|-------|-----------|
| `strategy1` | Усі класи реалізують `Serializable` |
| `strategy2` | Author, Book, Reader - НЕ Serializable; transient + writeObject/readObject |
| `strategy3` | Усі класи реалізують `Externalizable` (writeExternal/readExternal) |

## Запуск

```bash
cd src
javac strategy1/*.java strategy2/*.java strategy3/*.java
java strategy1.Strategy1Main
java strategy2.Strategy2Main
java strategy3.Strategy3Main
```
