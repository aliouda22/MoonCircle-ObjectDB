<div align="center">

# 🌙 Moon Circle

### Object-Oriented Database for a Card-Games Company

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JPA](https://img.shields.io/badge/JPA-59666C?style=for-the-badge)
![ObjectDB](https://img.shields.io/badge/ObjectDB-1E4D8C?style=for-the-badge)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=for-the-badge&logo=eclipseide&logoColor=white)

<img src="bundle.jpg" alt="Moon Circle gift bundle" width="520">

</div>

---

## 📖 Overview

**Moon Circle** is a card-games company that sells *Moon Night*, *The Circle*, *Star Race* and a complete gift bundle.

This project models the company's data using an **object-oriented database**. It is built with **Java + JPA + ObjectDB** for the **IS421 – Object-Oriented Database** course project.

## 📑 Table of Contents

- [Products](#-products)
- [Online Store](#-online-store)
- [Data Model](#-data-model)
- [Features](#-features)
- [Architecture](#-architecture)
- [Repository Files](#-repository-files)
- [Getting Started](#-getting-started)
- [Documentation](#-documentation)
- [Author](#-author)

---

## 🎴 Products

| Moon Night | The Circle | Star Race | Gift Bundle |
| :---: | :---: | :---: | :---: |
| <img src="moon-night.jpg" alt="Moon Night" width="170"> | <img src="the-circle.jpg" alt="The Circle" width="170"> | <img src="star-race.jpg" alt="Star Race" width="170"> | <img src="bundle.jpg" alt="Gift Bundle" width="170"> |
| **280 LE** | **240 LE** | 2–5 players | **600 LE** |
| 3–8 players · Age 15+ | 2–10 players · Age 8+ | Age 8+ | 3 games in 1 box |

## 🛒 Online Store

<p align="center">
  <img src="store_moonnight.jpg" alt="Store page – Moon Night" width="48%">
  <img src="store_circle_bundle.jpg" alt="Store page – The Circle and bundle" width="48%">
</p>

---

## 🗂 Data Model

The database contains **3 entity types**:

| Entity | Description | Main attributes |
| --- | --- | --- |
| `Game` | A card game sold by the company | `name`, `arabicName`, `price`, `players`, `minAge`, `stock` |
| `Customer` | A person who buys games | `name`, `email`, `city` |
| `GameOrder` | A purchase linking a customer to a game | `customer`, `game`, `quantity`, `totalPrice` |

### Relationships

- `@OneToMany` from `Customer` and `Game` to `GameOrder`
- `@ManyToOne` from `GameOrder` to `Customer` and `Game`

<p align="center">
  <img src="fig_classes.png" alt="Class diagram" width="720">
</p>

---

## ✨ Features

**CRUD operations** for all 3 entities, implemented in `DB.java`: create, retrieve, update and delete.

**JPQL queries**

| Query type | Example |
| --- | --- |
| Named query | `Game.findAll` |
| `TypedQuery` with a named parameter | Games cheaper than a given price |
| Query on a relationship | Orders of one customer |
| Untyped `Query` with casting | Customers grouped by city |
| Aggregates | `COUNT`, `SUM`, `AVG`, `MAX` |

## 🏗 Architecture

<p align="center">
  <img src="fig_arch.png" alt="System architecture" width="720">
</p>

---

## 📁 Repository Files

| File | Purpose |
| --- | --- |
| `Game.java` | Entity: a card game |
| `Customer.java` | Entity: a customer |
| `GameOrder.java` | Entity: a purchase |
| `DB.java` | CRUD operations and queries |
| `Main.java` | Demo: runs every operation and prints the results |
| `Moon_Circle_Documentation.docx` / `.pdf` | Full project documentation |

## 🚀 Getting Started

**Requirements:** JDK, Eclipse IDE, and [ObjectDB](https://www.objectdb.com).

1. Install the JDK and Eclipse IDE.
2. Download ObjectDB from [objectdb.com](https://www.objectdb.com) and extract it.
3. In Eclipse, create a Java project and copy the `.java` files into its source folder.
4. Right-click the project → **Properties → Java Build Path → Libraries → Classpath → Add External JARs**, then select `objectdb-x.x.x/bin/objectdb.jar`.
5. Set the text encoding to **UTF-8** (**Project → Properties → Resource → Text file encoding**) so the Arabic game names are saved correctly.
6. Run `Main.java`.

The database file `moon_circle.odb` is created in the project folder. Open it with `objectdb-x.x.x/bin/explorer`.

## 📄 Documentation

The full project report is available here: **[Moon_Circle_Documentation.pdf](Moon_Circle_Documentation.pdf)** (Word version: [.docx](Moon_Circle_Documentation.docx)).

## 👤 Author

Developed by [@aliouda22](https://github.com/aliouda22) for the IS421 Object-Oriented Database course.
