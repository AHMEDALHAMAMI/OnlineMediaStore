# Online Media Store

A Java-based online media store project developed to demonstrate core Object-Oriented Programming (OOP) concepts.

## Overview

The **Online Media Store** allows users to browse different types of media, add items to a shopping cart, purchase media, leave reviews, and receive recommendations.

The project demonstrates how inheritance, encapsulation, polymorphism, method overriding, and Java collections can be used to build a simple object-oriented application.

## Features

* Manage users and their accounts
* Add and display different types of media
* Books, novels, and academic books
* Movies and music
* Shopping cart management
* Checkout and purchase management
* Book reviews and average ratings
* Bestseller classification
* Book stock management and restocking
* Movie recommendations
* Music playlist generation
* Media searching

## Project Structure

```text
src/
├── AcademicBook.java
├── Book.java
├── Main.java
├── Media.java
├── Movie.java
├── Music.java
├── Novel.java
├── Review.java
├── Store.java
└── User.java
```

## Class Hierarchy

```text
                    Media
                  /   |   \
                 /    |    \
              Book   Movie  Music
             /   \
            /     \
         Novel   AcademicBook
```

## Main Classes

### Media

The parent class for all types of media. It contains common attributes such as:

* Title
* Auteur
* ISBN
* Price

### Book

Extends `Media` and manages:

* Quantity
* Reviews
* Average rating
* Stock
* Bestseller status

### Novel

Extends `Book` and adds a genre.

### AcademicBook

Extends `Book` and adds a subject.

### Movie

Extends `Media` and manages movie duration and similar movie recommendations.

### Music

Extends `Media` and manages artists and music playlists.

### User

Manages:

* Shopping cart
* Purchased media
* Adding and removing items
* Checkout

### Review

Stores user reviews, ratings, and comments.

### Store

Manages:

* Users
* Media
* Media searching
* Displaying available media

## OOP Concepts Demonstrated

This project demonstrates several fundamental OOP concepts:

* **Encapsulation** – private attributes with getters and setters
* **Inheritance** – child classes inherit from parent classes
* **Polymorphism** – different media types are handled through the `Media` type
* **Method Overriding** – subclasses override `getMediaType()` and `toString()`
* **Abstraction through class relationships** – common functionality is defined in parent classes
* **Composition/Association** – users have shopping carts and purchased media, while books have reviews

## Technologies

* Java
* Object-Oriented Programming
* Java Collections Framework
* IntelliJ IDEA

## How to Run

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Make sure Java is configured correctly.
4. Open `Main.java`.
5. Run the `main()` method.

The `Main` class demonstrates the main functionality of the application.

## Example Operations

The application demonstrates operations such as:

```text
Create users
      ↓
Create media
      ↓
Add media to store
      ↓
Add reviews
      ↓
Add media to shopping cart
      ↓
Checkout
      ↓
Update stock
      ↓
Display purchased media
```

## Purpose

This project was developed as a practical exercise to apply Java Object-Oriented Programming concepts in a small real-world-style application.
