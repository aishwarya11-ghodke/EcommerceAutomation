# 🛒 Ecommerce Automation Testing Project (SauceDemo)

## 📌 Project Description
This is an Automation Testing project built using **Selenium WebDriver, TestNG, and Java**.
The project automates key user flows of the **SauceDemo e-commerce application**.

## 🧪 Test Scenarios Covered
- Valid Login
- Invalid Login
- Add Product to Cart
- Logout
- Screenshot capture on test failure

This project follows the **Page Object Model (POM)** design pattern.

---

## 🛠 Tools & Technologies Used
- Java (JDK 17)
- Selenium WebDriver
- TestNG
- Maven
- Eclipse IDE
- Git & GitHub
- ChromeDriver

---

## 📂 Project Structure
EcommerceAutomation
│
├── src/test/java
│ ├── base
│ │ └── BaseTest.java
│ ├── pages
│ │ ├── LoginPage.java
│ │ └── ProductsPage.java
│ ├── tests
│ │ ├── LoginTest.java
│ │ └── InvalidLoginTest.java
│ └── utils
│ ├── ConfigReader.java
│ ├── ScreenshotUtil.java
│ └── TestListener.java
│
├── src/test/resources
│ └── config.properties
│
├── Screenshots
├── pom.xml
├── testng.xml
└── README.md


---

## ▶️ How to Run the Project
1. Clone the repository
2. Import project into Eclipse as a **Maven Project**
3. Update Maven dependencies
4. Run `testng.xml` or individual test classes
5. View results in TestNG report
6. Screenshots will be captured automatically on failure

---

## 🧠 Design Pattern Used
**Page Object Model (POM)**
- Separates test logic and UI locators
- Improves readability and maintenance
- Industry standard automation approach

---

## 🧑‍💻 Author
**Aishwarya Latkar**  
Automation Testing – Fresher
