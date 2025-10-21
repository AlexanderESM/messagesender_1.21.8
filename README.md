# MessageSender Mod

Fabric мод для Minecraft 1.21.8, который позволяет отправлять сообщения в базу данных PostgreSQL через Protobuf.

## Функциональность

✅ **Реализовано:**
- GUI экран с полем ввода текста и кнопкой отправки
- Кодирование сообщений в Protobuf 3 (Google Protocol Buffers)
- Сетевая передача данных через Fabric Networking API
- Сохранение сообщений в PostgreSQL с использованием Hibernate + JPA
- Пул соединений HikariCP для оптимальной работы с БД
- Кейбинд 'M' для открытия GUI
- Официальные Mojang маппинги
- Gradle 8.14 с Protobuf плагином

## Архитектура

### Клиентская часть:
- `MessageScreen` - GUI экран с полем ввода
- `NetworkHandler` - отправка Protobuf сообщений на сервер
- `MessageSenderClient` - регистрация кейбинда

### Серверная часть:
- `MessageSender` - основной класс мода, регистрация сетевых пакетов
- `MessagePacket` - CustomPacketPayload для передачи Protobuf данных
- `DatabaseManager` - управление подключением к PostgreSQL через Hibernate
- `MessageEntity` - JPA Entity для таблицы messages

### Protobuf схема:
```protobuf
message Message {
  string text = 1;
}
```

## Настройка базы данных

1. Установите PostgreSQL
2. Создайте базу данных `minecraft`
3. Создайте таблицу:

```sql
CREATE TABLE messages (
    id SERIAL PRIMARY KEY,
    uuid UUID NOT NULL,
    text VARCHAR(256) NOT NULL
);
```

4. Настройте подключение в `DatabaseManager.java` или через конфигурационный файл

## Использование

1. Запустите сервер Minecraft с модом
2. Подключитесь к серверу
3. Нажмите клавишу **'M'** для открытия GUI
4. Введите сообщение (до 256 символов)
5. Нажмите **"Send"**
6. Сообщение будет закодировано в Protobuf и сохранено в PostgreSQL

## Технологии

- **Minecraft**: 1.21.8
- **Fabric API**: последняя версия
- **Java**: 21
- **Gradle**: 8.14
- **Protobuf**: 3.25.1 (Google Protocol Buffers)
- **PostgreSQL**: драйвер 42.7.1
- **Hibernate**: 6.4.1.Final с JPA
- **HikariCP**: 5.1.0 (пул соединений)
- **Mappings**: Официальные Mojang

## Применение Hibernate с JPA Repository

В текущей реализации используется базовый Hibernate SessionFactory. Для использования JPA Repository можно добавить:

```java
@Repository
public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
    List<MessageEntity> findByUuid(UUID uuid);
    List<MessageEntity> findByTextContaining(String text);
}
```

И настроить Spring Data JPA или использовать Hibernate с JPA EntityManager для более продвинутого управления данными.

## Сборка

```bash
./gradlew build
```

Готовый мод будет в `build/libs/messagesender-*.jar`