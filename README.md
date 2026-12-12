# # PamakBook — Social Network Graph Simulation

An object-oriented social network simulation and graph analysis desktop application built in **Java** with **Java Swing**.

## Architecture & Features
* **Graph-Based Social Modeling (`User`, `Groups`, `ClosedGroup`):** Models users as graph vertices and bidirectional friendships as edges, supporting open communities as well as restricted-access closed groups (`ClosedGroup` inheriting from `Groups`).
* **Graph Traversal & Recommendations:** Implements Breadth-First Search (BFS) / neighborhood traversal to discover mutual friends, suggest new connections, and compute network reachability.
* **Chronological Activity Feed (`Posts`):** Manages user-generated posts, timestamps, and aggregated network feeds across friends and joined groups.
* **Multi-Window Swing GUI (`frames`, `firstframe`, `secondframe`, `thirdframe`):** Interactive desktop interface for user login/selection, profile management, friend requests, group enrollment, and live feed updates.

## Build & Run
Requires **Java Development Kit (JDK 11+)**. From the repository root directory:

```bash
javac *.java
java Main
