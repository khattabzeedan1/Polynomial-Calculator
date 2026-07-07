# Polynomial GUI Calculator

> An advanced symbolic mathematics parser and GUI calculator built from scratch using Java Swing, powered by custom-built low-level data structures.

---
## 🎮 Overview

This project is an advanced, standalone **Polynomial GUI Calculator** built from scratch using **Java Swing & AWT**. Unlike standard arithmetic calculators, this system functions as a mini-mathematical parser capable of processing complex algebraic equations with symbolic variables ($x$). 

At its core, the calculator handles advanced operations—such as multi-degree polynomial division, multiplication, and dynamic variable evaluation—by programmatically managing custom-built data structures without relying on external evaluation libraries.

### 🧠 Core Computational Mechanics

- **Symbolic Expressions & Evaluation:** Supports full algebraic equations containing the unknown variable $x$. Users can perform standard arithmetic (addition, subtraction) as well as advanced operations like dividing a polynomial by another to get the quotient and remainder with the variable retained, or instantly evaluating the entire expression by substituting a specific numerical value for $x$.
- **Expression Parsing Engine:** Implements standard compiler-design algorithms to seamlessly tokenize and convert equations between **Infix**, **Postfix**, and **Prefix** notations.
- **Low-Level Data Structures:** - **`PolyLinkedList` & `Node`:** Used to represent polynomials dynamically, where each node explicitly tracks coefficients and exponents for precise symbolic manipulation.
  - **Custom Stacks & Queues:** Leveraged heavily to govern operator precedence, handle nested parentheses, and drive the notation conversion and evaluation pipelines.
---

## ✨ Features

- **Multi-Degree Polynomial Division:** Computes algebraic division, returning both the quotient and dynamic remainder with symbolic variables ($x$).
- **Dynamic Variable Evaluation:** Allows users to substitute the variable $x$ with any real numerical value to compute an instant scalar result.
- **Notation Parsing Engine:** Converts complex mathematical expressions seamlessly between **Infix**, **Postfix**, and **Prefix** layouts.
- **Custom UI Architecture:** Implements optimized layout boundaries utilizing structured GUI formatting components for responsive design.

---

## 🛠️ Data Structures & Architecture

The core of this application is engineered without relying on external mathematical libraries. It operates using:

1. **`PolyLinkedList.java` & `Node.java`:** A custom-built continuous linked list structure where each node encapsulates a polynomial term's coefficient and exponent.
2. **Custom Stacks & Queues:** Explicit low-level tracking implementations governing operator precedence, syntax tokenization, and expression parsing layers.

---

## 📸 Screenshots & Interface

| Calculator sign/sign up | Calculator Dashboard |
| :---: | :---: |
| ![Sign In Screen](assets/sign.png)|![Calculator Dashboard](assets/dash.png) |

---

## 🚀 Getting Started & Compilation

Ensure you have the Java Development Kit (JDK 8 or higher) installed. Run the following commands to execute the project via your terminal:

```bash
# Clone the repository
git clone [https://github.com/khattabzeedan1/Polynomial-Calculator-GUI.git](https://github.com/khattabzeedan1/Polynomial-Calculator-GUI.git)

# Navigate into the source directory
cd Polynomial-Calculator-GUI/src

# Compile all architectural Java components
javac project_GUI/*.java

# Run the main entry application
java project_GUI.Sign_in