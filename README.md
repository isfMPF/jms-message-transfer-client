# JMS Message Transfer Client

## Описание
Приложение на Java для переноса сообщений между двумя очередями ActiveMQ Classic с использованием Jakarta JMS.

## Технологии
- Java 21
- Apache ActiveMQ Classic 6.4.0
- Jakarta JMS
- Maven

## Принцип работы
1. Подключается к ActiveMQ.
2. Получает сообщения из `queue1`.
3. Отправляет сообщения в `queue2` без изменения содержимого.
4. Использует транзакционную JMS Session (`commit` / `rollback`).

## Настройки подключения
По умолчанию:
- Broker URL: `tcp://localhost:61616`
- Username: `admin`
- Password: `admin`


## Запуск
1. Запустить ActiveMQ.
2. Запустить `MessageTransferClient.main()`.

## Пример ввода сообщения

1. Открыть веб-консоль ActiveMQ: http://127.0.0.1:8161/admin
2. Перейти в раздел **Queues**.
3. Выбрать очередь `queue1`.
4. Нажать **Send To**.
5. Заполнить поля.
6. Нажать **Send**.

Клиент получит сообщение из `queue1` и перенесёт его в `queue2`.

## Пример результата в консоли

```text
Получено сообщение из queue1
Сообщение успешно отправлено в queue2
```

## Мониторинг
Веб-консоль ActiveMQ: http://127.0.0.1:8161/admin

## Очереди
- `queue1` — исходная очередь.
- `queue2` — целевая очередь.
