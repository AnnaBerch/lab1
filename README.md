# Лабораторная 1. Конвертер (MVC)

Вариант 24 — углы: градусы / радианы / грады, плюс синус и косинус.

JavaFX, архитектура MVC:
- `model/ConverterModel` — коэффициенты и расчёты
- `ConverterView.fxml` — интерфейс
- `controller/ConverterController` — связывает интерфейс и модель
- `util/InputValidator` — проверки ввода (пусто / не число / слишком большое)

## Запуск

```
mvn javafx:run
```

Или открыть папку как Maven-проект и запустить класс `Launcher`.
