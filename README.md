Shaadi.com Login Automation (Hybrid Driven Framework)
📌 Project Overview

This project automates the login and logout functionality of Shaadi.com
 using Selenium WebDriver with Java.
It follows a Hybrid Driven Framework by separating:

Test Data & Locators (stored in a .properties file)

Test Scripts (written in Java)

The framework makes it easy to maintain and scale automation scripts.



🛠️ Tools & Technologies Used

Programming Language: Java

Automation Tool: Selenium WebDriver

Build Tool: Maven

Frameworks: Hybrid Driven (Data + Keyword Driven)

Browser: Chrome

IDE: Eclipse

Property File: For storing locators & test data



📂 Project Structure
HybridDrivenFrameworkTest
│
├── src
│   └── com.gqt.tests
│       └── ShadiLoginTest.java   # Main automation script
│
├── src
│   └── com.gqt.utilities
│       └── ShadiDataKey.properties  # Stores locators & test data
│
└── pom.xml   # Maven dependencies
