# Binary Search Tree Demonstration

[![CI](https://github.com/L1S24BSSE0071/binary-search-tree-demonstration/actions/workflows/ci.yml/badge.svg)](https://github.com/L1S24BSSE0071/binary-search-tree-demonstration/actions/workflows/ci.yml)
![Java 8+](https://img.shields.io/badge/java-8%2B-orange)
![License: MIT](https://img.shields.io/badge/license-MIT-green)

A menu-driven Java command-line application demonstrating the implementation and operations of a Binary Search Tree (BST). A practical example of recursive algorithms and data structure management in Java.

## Features

- **Insert** — add nodes to the tree dynamically.
- **Search** — recursively search for specific values within the tree.
- **Traversals** — display the tree in three orders:
  - **Inorder** (Left, Root, Right) — values in sorted ascending order.
  - **Preorder** (Root, Left, Right).
  - **Postorder** (Left, Right, Root).
- **Delete** — handles leaf nodes, nodes with one child, and nodes with two children (using the inorder successor / minimum-value strategy).
- **Min/Max** — instantly find the smallest and largest values currently in the tree.

## Menu

```
1. Insert Data
2. Search Data
3. Display Tree
4. Delete Data
5. Min and Max Values
6. Exit
```

Choosing **Display Tree** asks for the traversal order (Preorder, Postorder, or Inorder).

## Project structure

The whole program lives in a single source file with three classes:

```
src/
└── BinarySearchTree.java
    ├── Node                     # Tree node: data, left child, right child
    ├── BinarySearchTreeManager  # Core logic: recursive insert, delete, traversals
    └── BinarySearchTree         # Main driver: Scanner input loop and menu
```

## How to run

### Prerequisites

- Java Development Kit (JDK) 8 or higher.

### Compile and run

```bash
git clone https://github.com/L1S24BSSE0071/binary-search-tree-demonstration.git
cd binary-search-tree-demonstration
javac -d out src/*.java
java -cp out BinarySearchTree
```

On Windows, the same commands work in PowerShell or Command Prompt.

## About

A data structures coursework project demonstrating recursive tree algorithms — insertion, search, deletion, and depth-first traversals — in a small, readable codebase.

## License

This project is licensed under the [MIT License](LICENSE).
