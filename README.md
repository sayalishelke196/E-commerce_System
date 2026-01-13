# E-commerce_System

## 📌 Project Overview
The **E-Commerce System** is a **console-based application** built using **Java** that simulates an online shopping experience.  
The project focuses on **Advanced Object-Oriented Programming concepts**, demonstrating how real-world applications can be modeled using inheritance, polymorphism, abstraction, and encapsulation.

Key highlights:
- Users can browse products from multiple categories: **Electronics, Clothing, and Books**  
- Each product type has its **own discount calculation**  
- Users can **add, remove, and view products** in their shopping cart  
- The system maintains **updated cart totals** after each operation  

This project helps in understanding **modular programming** and **package organization**, making it **exam-ready and portfolio-ready**.

---

## 🛠️ Technical Stack & Concepts Used

- **Programming Language:** Java (JDK 8+)  
- **IDE:** Eclipse / IntelliJ IDEA / STS  
- **OOP Concepts:**  
  - Inheritance & Class Hierarchy  
  - Abstract Classes & Method Overriding  
  - Polymorphism  
  - Encapsulation & Getters/Setters  
  - Static vs Instance Members  
  - Package organization and imports  
- **Data Structures:**  
  - `HashMap` for storing products  
  - `ArrayList` for cart management  

---

## 📁 Project Structure

ECommerceSystem/
│
├── products/ # Product hierarchy
│ ├── Product.java # Abstract base class
│ ├── ElectronicsProduct.java
│ ├── ClothingProduct.java
│ └── BookProduct.java
│
├── cart/ # Shopping cart management
│ ├── CartItem.java
│ └── ShoppingCart.java
│
└── com/ecommerce/ # Main program
└── Main.java # Console interface and menu

yaml
Copy code

---

## ✅ Features

### Product Management
- Multiple categories with separate **discount rules**  
- Display product **ID, Name, Price, Discount, Final Price**  

### Shopping Cart
- Add products to the cart  
- Remove products from the cart  
- View **updated cart** after each operation  
- Calculate **total price** dynamically  

### User-Friendly Console Menu
- Menu options for **viewing products, adding, removing, and checking cart**  
- Input validation to prevent errors like `InputMismatchException`  

---

## 🎮 Sample Console Menu

=== E-COMMERCE SYSTEM ===

View Products

Add to Cart

View Cart

Remove Product

Exit
Enter choice:

markdown
Copy code

**Example flow:**

1. User selects **1** → views all available products  
2. User selects **2** → adds product by ID and quantity  
3. User selects **3** → views the updated cart  
4. User selects **4** → removes a product from the cart  
5. User selects **5** → exits the application  

---

## ⚙️ Setup Instructions

### Prerequisites
- Install **Java JDK 8 or above**  
- Install **Eclipse, IntelliJ IDEA, or STS**  

### Steps
1. Clone the repository or download the project folder.  
2. Open the project in your IDE.  
3. Ensure the **package structure** is maintained: `products`, `cart`, `com.ecommerce`.  
4. Run the `Main.java` file.  
5. Use the console menu to interact with the system.  

**Tip:** Always enter **menu numbers (1–5)** and product IDs (e.g., `E001`) only when prompted.  

---

## 🧪 Sample Output

=== E-COMMERCE SYSTEM ===

View Products

Add to Cart

View Cart

Remove Product

Exit
Enter choice: 1

Products Available:
E001 | Smartphone | ₹45000.0
C001 | T-Shirt | ₹1020.0
B001 | Java Book | ₹720.0

Copy code
Cart After Adding Items:
ID Name Price Qty Total
E001 Smartphone ₹45000.0 1 ₹45000.0
C001 T-Shirt ₹1020.0 2 ₹2040.0
Total Amount: ₹47040.0

yaml
Copy code

---

## 🚀 Learning Outcomes
- Mastered **Advanced OOP concepts** in Java  
- Built a **realistic e-commerce application**  
- Learned **package organization and modular programming**  
- Practiced **cart and product management logic**  
- Strengthened debugging and error handling skills  

---

## 🔮 Future Enhancements
- Add **update quantity** feature  
- Implement **checkout with GST calculation**  
- Save orders to **file or database**  
- Add **customer management and login system**  
- Create **GUI version** using JavaFX or Swing  
- Convert it into a **full-stack web application**  

---

## 👩‍💻 Developed By
**Sayali Shelke**  
B.Sc. Computer Science  
Java | OOP | Backend Development  

---

## 📜 License
This project is for **educational purposes only**.