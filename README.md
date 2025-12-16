# Binary Search Tree (BST) CLI Manager

A comprehensive, menu-driven Java application demonstrating the implementation and operations of a Binary Search Tree (BST). This project serves as a practical example of recursive algorithms and data structure management in Java.

## 📋 Features

This application provides a command-line interface (CLI) to perform the following operations:

* **Dynamic Insertion:** Add nodes to the tree (duplicates are handled based on logic).
* **Search Capability:** Recursively search for specific values within the tree.
* **Tree Traversals:** View the tree data in three distinct orders:
    * **Inorder:** (Left, Root, Right) - Returns values in sorted ascending order.
    * **Preorder:** (Root, Left, Right).
    * **Postorder:** (Left, Right, Root).
* **Node Deletion:** handles leaf nodes, nodes with one child, and nodes with two children (using the inorder successor/min-value strategy).
* **Min/Max Analysis:** Instantly find the smallest and largest values currently in the tree.

## 🛠️ Technical Implementation

The project consists of three main classes:
1.  **`Node`**: Defines the structure of a tree node (Data, Left Child, Right Child).
2.  **`BinarySearchTreeManager`**: Contains the core logic for recursive insertions, deletions, and traversals.
3.  **`BinarySearchTree`**: The main driver class containing the `Scanner` input loop and menu logic.

## 🚀 How to Run

### Prerequisites
* Java Development Kit (JDK) installed (Java 8 or higher recommended).

### Compilation
Open your terminal or command prompt, navigate to the directory containing the file, and run:

```bash
javac BinarySearchTree.java
