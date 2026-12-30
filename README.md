# Grocery Store API

A Spring Boot API that runs an online grocery store, so shoppers can browse products and manage their profile.

## Description of the Project

This API runs an online grocery store. Shoppers can browse and search products and update their profile. 
Admins can manage categories and products. I also fixed two product bugs and added unit tests.
## Features

- Browse products by category
- Search products with filters
- Admins add, update, and delete categories
- Fixed two product bugs, search and stock
- View and update profile

## User Stories



- As a shopper, I want to browse products by category, so that I can find what I need faster. As an admin, I want to manage the categories, so that the store stays organized.
- As a shopper, I want search and filters to show every matching product, so that I don’t miss anything.
- As an admin, I want stock updates to save, so that the inventory is correct.
- As a developer, I want unit tests for the search and stock fixes, so I know right away if they break again.
- As a shopper, I want to see and edit my profile, so my info stays up to date.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySQL Workbench
- Insomnia, for testing the API

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open the class with the main method
5. Click the green Run button next to main.
6. Open the Grocery Store website in your browser.


## Technologies Used

- Java 17
- IntelliJ IDEA
- Spring Boot
- MySQL
- Maven
- JUnit and Mockito, for unit tests
## Demo


![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of


```java
@Test
void searchNoFilters() {
    Product featured = new Product();
    featured.setFeatured(true);
    Product notFeatured = new Product();
    notFeatured.setFeatured(false);

    when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));

    List<Product> result = productService.search(null, null, null, null);

    assertEquals(2, result.size());
}
```
This test makes sure search returns all products.

## Future Work

- Shopping cart
- Checkout 

## Resources


- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Capstone 3 project PDF
- W3Schools: https://www.w3schools.com/
- Got it. Add this under Resources:
- Claude (AI), for explanations.

## Author
**Natanim M Sintayehu**
## Thanks
- Thank you to Raymond for teaching us.
