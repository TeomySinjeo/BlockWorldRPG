# BlockWorldRPG

**BlockWorldRPG** — консольная RPG-игра на JAVA, созданная для КТ7, КТ8 и КТ9, которая имеет в себе все 5 порождающих, 11 поведенческих и 7 структурных паттернов проектирования

В моей игре можно создать своего персонажа, выбрать оружие и броню, настроить характеристики и клонировать мобов. Поведенческие и структурные паттерны реализованы в коде проекта и пока что проверяются только с помощью автоматических тестов :(

## Используемые технологии

- Java 25
- Maven
- JUnit 5
- IntelliJ IDEA
- Git и GitHub
- GitHub Actions

## Использованные паттерны проектирования

### Порождающие паттерны

### 1) Singleton

Класс `GameSettings` позволяет существовать только одному экземпляру настроек игры

Используется для хранения общих параметров игрового процесса

### 2) Factory Method

Реализован через `CharacterFactory` и его подклассы:

- `WarriorFactory` — создание воина
- `MageFactory` — создание мага
- `ArcherFactory` — создание лучника

Помогает создавать персонажей разных классов, не связывая код с конкретными реализациями создания

### 3) Abstract Factory

Реализован через `EquipmentFactory`

Создаются две фабрики:

- `FreedomEquipmentFactory` — экипировка Стороны Свободы
- `VoidEquipmentFactory` — экипировка Бесконечной Бездны

Каждая фабрика создает совместимый набор экипировки: оружие и броню

### 4) Builder

Класс `CharacterBuilder` позволяет пошагово создавать персонажа и настраивать его характеристики

Это делает процесс создания персонажей более удобным

### 5) Prototype

Класс `EnemyPrototype` реализует клонирование мобов

Позволяет создавать новые клоны на основе уже существующего моба

---

### Поведенческие паттерны

### 6) Chain of Responsibility

Создан через классы `DamageHandler`, `ArmorHandler`, `ShieldHandler` и `DamageChain`

Позволяет пошагово обрабатывать входящий урон: сначала его уменьшает броня, затем щит

### 7) Command

Реализован через:

- `GameCommand` — интерфейс
- `AttackCommand` — атака
- `HealCommand` — лечение
- `DefendCommand` — защита
- `CommandInvoker` — исполнитель

Позволяет представлять игровые действия в виде отдельных объектов и выполнять их с помощью паттерна

### 8) Interpreter

Работает через `Expression`, `ComparisonExpression`, `AndExpression` и `ExpressionParser`

Позволяет разбирать и проверять простые логические выражения, основанные на характеристиках персонажа, например здоровье, силе и броне

### 9) Iterator

Реализован через `GameItem`, `Inventory` и `InventoryIterator`

Используется для последовательного перебора предметов инвентаря

### 10) Mediator

Сделан через `BattleMediator`, `BattleParticipant`, `GameBattleMediator` и `BattleSetup`

Позволяет участникам сражения взаимодействовать друг с другом через посредника — медиатора

### 11) Memento

Основан на `CharacterMemento`, `CharacterOriginator` и `CharacterHistory`

Дает возможность сохранять состояние персонажа и восстанавливать его в дальнейшем. Также реализована возможность отмены последних изменений

### 12) Observer

Реализован через `GameEvent`, `GameObserver`, `GameEventManager` и `BattleLogObserver`

Помогает подписывать игроков на игровые события и автоматически уведомлять их при возникновении этих событий

### 13) State

Собран из `CharacterState`, `CharacterStateContext`, `NormalState`, `StunnedState` и `DeadState`

Изменяет поведение персонажа в зависимости от его текущего состояния: обычного, оглушенного или мертвого

### 14) Strategy

Реализован через `CombatStrategy`, `AggressiveStrategy`, `DefensiveStrategy`, `BalancedStrategy` и `CombatCharacter`

Позволяет менять алгоритм ведения боя в зависимости от выбранной стратегии: агрессивной, защитной или сбалансированной

### 15) Template Method

Реализован через `GameChallenge`, `DungeonChallenge` и `BossChallenge`

Определяет общий порядок прохождения игрового испытания, позволяя подклассам реализовывать отдельные этапы по-своему

### 16) Visitor

Реализован через `CharacterVisitor`, `GameCharacter`, `WarriorUnit`, `MageUnit`, `ArcherUnit`, `CombatPowerVisitor` и `CharacterInfoVisitor`

Позволяет добавлять новые операции над разными типами персонажей без изменения самих классов персонажей

---

### Структурные паттерны

### 17) Adapter

Реализован через `Inventory`, `LegacyInventory` и `LegacyInventoryAdapter`

Позволяет изменить старый интерфейс инвентаря к новому, благодаря чему классы с разными интерфейсами могут работать вместе

### 18) Composite

Реализован через `QuestComponent`, `QuestTask` и `Quest`

Позволяет объединять задания в совокупные квесты

### 19) Bridge

Реализован через `Renderer`, `GameEntity`, `PlayerEntity`, `EnemyEntity` и `ConsoleRenderer`

Отделяет абстракцию игровых сущностей от реализации их отображения. Это позволяет независимо расширять типы сущностей и способы их отображения

### 20) Decorator

Реализован через `Item`, `BasicItem`, `ItemDecorator`, `EnchantedItemDecorator` и `CursedItemDecorator`.

Позволяет добавлять предметам новые зачарования без изменения исходного класса предмета

### 21) Flyweight

Реализован через `TileType`, `Tile` и `TileFactory`.

Позволяет повторно использовать общие объекты типов игровых блоков, например для создания мира

### 22) Facade

Реализован через `GameFacade`, `GameWorld`, `PlayerService` и `QuestService`.

Предоставляет единый интерфейс для взаимодействия с несколькими подсистемами игры, упрощая запуск игрового процесса

### 23) Proxy

Реализован через `SaveService`, `RealSaveService` и `SaveServiceProxy`.

Позволяет контролировать доступ к сохранению игры через объект, который проверяет права перед обращением к основному сервису

---

## Тестирование

Для проверки кода используется JUnit 5

В проекте предусмотрено **132 автоматических теста** для проверки работы всех реализованных паттернов

Тесты порождающих паттернов:

- `GameSettingsTest`
- `CharacterFactoryTest`
- `EquipmentFactoryTest`
- `CharacterBuilderTest`
- `EnemyPrototypeTest`

Тесты поведенческих паттернов:

- `DamageChainTest`
- `CommandTest`
- `ExpressionParserTest`
- `InventoryIteratorTest`
- `BattleMediatorTest`
- `CharacterMementoTest`
- `GameEventManagerTest`
- `CharacterStateTest`
- `CombatStrategyTest`
- `GameChallengeTest`
- `CharacterVisitorTest`

Тесты структурных паттернов:

- `AdapterTest`
- `CompositeTest`
- `BridgeTest`
- `DecoratorTest`
- `FlyweightTest`
- `FacadeTest`
- `ProxyTest`

После полного запуска `mvn test` можно проверить, что все тесты успешно проходят

## Автоматическая проверка

Я использовал GitHub Actions

Workflow: `.github/workflows/tests.yml`

Статус последней проверки: **Success** (Тоже можете сами посмотреть)

## Запуск проекта

Для запуска проекта необходимы:

- JDK 25
- Maven

### Через IntelliJ IDEA

1. Открыть проект `BlockWorldRPG`
2. Дождаться загрузки Maven
3. Перейти по пути `src/main/java/rpg/Main.java`
4. Запустить метод `main()`

### Запуск тестов

В окне Maven открыть раздел `Lifecycle` и запустить команду `test`

Также тесты можно запустить через терминал командой:

```bash
mvn test
```

## Структура проекта

```text
BlockWorldRPG/
├── .github/
│   └── workflows/
│       └── tests.yml
├── src/
│   ├── main/
│   │   └── java/rpg/
│   │       ├── Main.java
│   │       ├── config/
│   │       ├── character/
│   │       ├── factory/
│   │       ├── equipment/
│   │       ├── builder/
│   │       ├── prototype/
│   │       ├── behavioral/
│   │       │   ├── chain/
│   │       │   ├── command/
│   │       │   ├── interpreter/
│   │       │   ├── iterator/
│   │       │   ├── mediator/
│   │       │   ├── memento/
│   │       │   ├── observer/
│   │       │   ├── state/
│   │       │   ├── strategy/
│   │       │   ├── templatemethod/
│   │       │   └── visitor/
│   │       └── structural/
│   │           ├── adapter/
│   │           ├── composite/
│   │           ├── bridge/
│   │           ├── decorator/
│   │           ├── flyweight/
│   │           ├── facade/
│   │           └── proxy/
│   └── test/
│       └── java/rpg/
│           ├── behavioral/
│           └── structural/
├── pom.xml
├── .gitignore
└── README.md
```
