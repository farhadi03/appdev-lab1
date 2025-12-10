# 🦸 Spring Heroes Application

This is a Java application built with Spring (without Spring Boot) to demonstrate **decoupled architecture** using
interfaces, multiple service implementations, and a repository layer. The application loads a list of superheroes from
either the DC or Marvel universe and displays them using two different service styles.

**Kotlin** may be used in Spring but as most systems are currently written in Java we will stick with that. However
if you decide to use Kotlin that's fine. IntelliJ facilitates conversion - copy Java code into a Kotlin file, IntelliJ
offers to convert it for you. This is a great way to learn. I have done this with two of the unit test classes.

## 📁 Project Structure

ie.spring.heroes
├── daos
│   ├── devdata
│   │   ├── DC.java
│   │   ├── Marvel.java
│   │   └── HeroesList.java
│   ├── entities
│   │   └── Hero.java
│   ├── HeroRepository.java
│   └── HeroRepositoryImplementation.java
├── service
│   ├── HeroService.java
│   ├── HeroServiceImplBasic.java
│   └── HeroServiceImplFancy.java
└── HeroesApplication.java

## 🚀 Application Overview

The `HeroesApplication` class is the main entry point. It demonstrates how to:

* Use the Repository Pattern to abstract hero data access.
* Swap between DC and Marvel heroes using implementations of the `HeroesList` interface.
* Display hero data using different service implementations (`HeroServiceImplBasic` and `HeroServiceImplFancy`).

## 🔧 Configuration

Currently, the `HeroesList` implementation is hardcoded to `DC`.
To use Marvel heroes instead, just change this line in `HeroesApplication.java`:

HeroesList heroesList = new DC(); // Change to new Marvel() for Marvel heroes

## 🧱 Core Components

### `Hero`

A simple POJO representing a superhero with:

* `name`
* `realName`
* `powers` (a list of powers)

### `HeroesList`

An interface representing a list of heroes (`getHeroes()`), with two implementations:

* `DC.java`
* `Marvel.java`

These simulate a data base.

### `HeroRepository`

A DAO interface to abstract access to heroes. This simulates the data access (repository) layer. In a real application
this might be implemented using, for example, SQL or NoSQL.

### `HeroService`

A service interface with two implementations:

* `HeroServiceImplBasic`: Basic display of hero data.
* `HeroServiceImplFancy`: Fancy or decorated display output.