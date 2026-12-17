# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a **Vehicle Management System** implemented in Java to demonstrate core Object-Oriented Programming (OOP) principles: **abstraction**, **inheritance**, **method overriding**, **composition**, and **aggregation**.

- **Abstraction**: The `Vehicle` class is abstract, defining a common interface (`startEngine()`, `stopEngine()`) while providing shared concrete functionality (`displayInfo()`, `displayAssignedDriver()`).
- **Inheritance**: `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, inheriting shared fields (`brand`, `year`) and chaining constructors with `super`.
- **Composition & Aggregation**: Each `Vehicle` holds a `Driver` reference (composition), while a single `Driver` can be assigned to multiple vehicles (aggregation).

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass)**
  - Fields: `protected String brand`, `protected int year`, `private Driver driver`
  - Abstract methods: `startEngine()`, `stopEngine()`
  - Concrete methods: `displayInfo()`, `displayAssignedDriver()`
- **`Car` (Subclass of `Vehicle`)**
  - Additional fields: `private int doors`, `private String fuelType`
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`
- **`Motorcycle` (Subclass of `Vehicle`)**
  - Additional field: `private boolean hasSidecar`
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`
- **`Truck` (Subclass of `Vehicle`)**
  - Additional fields: `private double capacity`, `private int numAxles`
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`
- **`Driver`**
  - Fields: `private String name`, `private String licenseNumber`
  - Method: `displayDriverInfo()`

### Access Modifiers Used
- `protected` is used for `brand` and `year` in `Vehicle` so subclasses can directly access them while keeping them hidden from unrelated classes in other packages.
- `private` is used for subclass-specific attributes (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`) and `Driver` fields to enforce encapsulation.
- `public` is used for constructors, getters/setters, and core behavioral methods.

## C. Instructions to Compile and Run
From the project root directory, run:
```bash
cd src
javac *.java
java Main
D. Screenshots
E. Reflection Section
Using inheritance significantly simplified the design by placing shared properties (brand, year) and driver-management logic inside the abstract Vehicle superclass. Instead of duplicating the same fields and methods across Car, Motorcycle, and Truck, each subclass only defines its unique attributes and reuses the superclass constructor via super(brand, year). This also made it possible to store different vehicle types inside a single Vehicle[] array and process them uniformly in a loop.

Method overriding allowed each subclass to customize behavior while preserving a consistent interface—for example, starting a Truck's heavy diesel engine behaves differently from starting a Car or Motorcycle, even though Main.java simply calls v.startEngine(). While working with access modifiers, the main challenge was deciding between protected and default (package-private) visibility versus private with getters. Making brand and year protected made subclass formatting straightforward, while keeping driver and subclass-specific fields private ensured proper encapsulation and safe null handling.
3. Нажми зелёную кнопку **`Commit changes...`** в правом верхнем углу → оставь *Commit directly to the `feature/docs` branch* → **`Commit changes`**[cite: 16].

### 2. Загрузи скриншот `output.png`
1. В ветке **`feature/docs`** нажми кнопку **`+`** (рядом с названием ветки слева) или **Add file → Create new file**.
2. В поле имени файла впиши: `docs/screenshots/README.md` (оставь файл пустым и нажми **Commit changes... → Commit changes** — это создаст папку).
3. Перейди в папку **`docs/screenshots/`** слева.
4. Нажми **Add file → Upload files**, перетащи туда свой сохранённый скриншот **`output.png`** и нажми **`Commit changes`**.

### 3. Слей `feature/docs` в `main` и сдай
1. Перейди на вкладку **`Pull requests`** (сверху в меню)[cite: 16].
2. Нажми **`Compare & pull request`** → **`Create pull request`** → **`Merge pull request`** → **`Confirm merge`**.
3. Открой вкладку **`Code`** (ветка **`main`**) и проверь, что:
   * В папке `src/` лежат ровно 6 файлов (после твоего пуша из IntelliJ IDEA).
   * В `README.md` отображается весь текст и подгрузился скриншот `output.png`.
4. Скопируй ссылку `[https://github.com/yyuiop206-del/assignment2-vehicle-system](https://github.com/yyuiop206-del/assignment2-vehicle-system)` и прикрепи её в **Assignment 2** на Moodle.
## D. Screenshots
![Program Output](docs/screenshots/output.png)
