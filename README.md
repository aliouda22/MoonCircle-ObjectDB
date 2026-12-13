# 🌙 Moon Circle – Object-Oriented Database

<p align="center"><img src="docs/images/bundle.jpg" width="380" alt="Moon Circle gift bundle"></p>

An object-oriented database for **Moon Circle**, a card-games company that sells
*Moon Night*, *The Circle*, *Star Race* and a complete gift bundle.
Built with **Java + JPA + ObjectDB** for the IS421 Object-Oriented Database project.

## Products

| Moon Night | The Circle | Star Race | Gift Bundle |
|:---:|:---:|:---:|:---:|
| <img src="docs/images/moon-night.jpg" width="170"> | <img src="docs/images/the-circle.jpg" width="170"> | <img src="docs/images/star-race.jpg" width="170"> | <img src="docs/images/bundle.jpg" width="170"> |
| 280 LE · 3–8 players · 15+ | 240 LE · 2–10 players · 8+ | 2–5 players · 8+ | 600 LE · 3 games in 1 box |

## Online store

<p align="center"><img src="docs/images/store_moonnight.jpg" width="430"> <img src="docs/images/store_circle_bundle.jpg" width="430"></p>

## Entities (3 types)

| Entity | Description | Main attributes |
|---|---|---|
| `Game` | A card game sold by the company | name, arabicName, price, players, minAge, stock |
| `Customer` | A person who buys games | name, email, city |
| `GameOrder` | A purchase (links a customer to a game) | customer, game, quantity, totalPrice |

**Relationships**

![Class diagram](docs/images/fig_classes.png)

- `@OneToMany` from `Customer` and `Game` to `GameOrder`
- `@ManyToOne` from `GameOrder` to `Customer` and `Game`

## What the project does

- **CRUD** – create, retrieve, update and delete for all 3 entities (`DB.java`).
- **Queries (JPQL)**
  - Named query (`Game.findAll`)
  - `TypedQuery` with a named parameter (games cheaper than a price)
  - Query on a relationship (orders of one customer)
  - Untyped `Query` with casting (customers by city)
  - Aggregates: `COUNT`, `SUM`, `AVG`, `MAX`

## Architecture

![Architecture](docs/images/fig_arch.png)

## Project structure

```
src/moon_circle/
├── Game.java        # entity
├── Customer.java    # entity
├── GameOrder.java   # entity
├── DB.java          # CRUD + queries
└── Main.java        # demo: runs every operation and prints results
docs/
├── Moon_Circle_Documentation.docx   # full documentation (Word)
├── Moon_Circle_Documentation.pdf    # same, PDF
└── images/
```

📄 **Full documentation:** [`docs/Moon_Circle_Documentation.pdf`](docs/Moon_Circle_Documentation.pdf)

## How to run

1. Install **JDK** and **Eclipse IDE**.
2. Download **ObjectDB** from [objectdb.com](https://www.objectdb.com/) and extract it.
3. In Eclipse: create a Java project and copy the `src/moon_circle` folder into it.
4. Right-click the project → **Properties → Java Build Path → Libraries → Classpath → Add External JARs** → select `objectdb-x.x.x/bin/objectdb.jar`.
5. Set the text encoding to UTF-8 (**Project → Properties → Resource → Text file encoding → UTF-8**) so the Arabic game names are saved correctly.
6. Run `Main.java`. The database file `moon_circle.odb` is created in the project folder
   and can be opened with `objectdb-x.x.x/bin/explorer`.

## Team

- Student Name (Group X)
- Student Name (Group X)
