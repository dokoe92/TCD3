TCD3 - Assignment 1
===================

## 1. TSP Solver

The *Traveling Salesperson Problem (TSP)* is a combinatorial optimization problem, where you need to find the 
shortest round-trip to visit $n$ locations (cities) exactly once and then return to the starting point. It belongs to 
the class of NP-hard problems, which means that all known algorithms for solving the TSP have exponential asymptotic 
runtime complexity. The following figure shows the TSP instance *ch130* and its optimal solution from the TSPLib[^1] 
benchmark library.

![TSP instance ch130 and its optimal solution](images/ch130.png)

One approach to deal with hard optimization problems as the TSP is to use metaheuristics. Metaheuristic algorithms, 
such as Evolutionary Algorithms, Simulated Annealing, or Tabu Search, are generic solvers (often inspired by nature) 
which try to improve a solution iteratively. Thereby they cannot guarantee that a global optimal solution is ever 
found, but they often can find sufficiently good solutions in acceptable time.

Evolutionary Algorithms are inspired by the natural evolution of species and try to improve a population of 
solutions in an artificial evolutionary process. *Genetic Algorithms (GAs)* are one kind of Evolutionary Algorithms 
which start with a population of randomly generated solutions. In each iteration children are created by selecting 
parent solutions of above-average quality (selection), combining these two parent solutions to cross a new child 
(crossover), mutating this child with a small probability (mutation), and replacing the old generation with the new 
one (replacement). The following figure shows this basic cycle of each Genetic Algorithm. In this way the quality of 
the solutions in the population is increased over time and the algorithm usually terminates after a given number of 
generations.

![Basic cycle of a Genetic Algorithm](images/ga_cycle.png)

To encode a valid round-trip in each individual of the population, an array can be used to store a permutation. This 
form of solution encoding is called path encoding, where each number in the permutation represents a city. An 
example for a small TSP of 6 cities is shown in the following figure. For crossing and mutating permutations 
specific operators are required, which assure that only valid permutations are created to avoid invalid individuals 
(e.g., OrderCrossover, CyclicCrossover, InversionMutator, etc.).

![Path encoding of a TSP solution](images/path_encoding.png)

In this repository you find the source code of a small class library for solving TSPs with GAs. A class diagram of 
this library is shown in the following figure.

![Class diagram of the TSPSolver class library](images/class_diagram.png)

This class library does not provide any unit tests yet, which has to be changed immediately. Study the provided code 
carefully and implement unit tests for the following classes:
* **Task 1.a (5 Points)**: Permutation
* **Task 1.b (5 Points)**: Solution
* **Task 1.c (5 Points)**: RandomSelector
* **Task 1.d (5 Points)**: InversionMutator

Your goal is to achieve 100% line and branch coverage of these classes, which you should also evaluate and document:
* **Task 1.e (4 Points)**: Evaluate and show line and branch coverage

As discussed in the lecture, remember that test code is first-class code. Be careful and implement clean and 
readable tests.

**Concluding Remark:**  
If you like Evolutionary Algorithms and metaheuristics in general, have a look at the work of our research group 
Heuristic and Evolutionary Algorithms Laboratory (HEAL)[^2] of the Software Engineering Department and at our 
open-source optimization environment HeuristicLab[^3]. :)

[^1]: http://comopt.ifi.uni-heidelberg.de/software/TSPLIB95
[^2]: https://heal.heuristiclab.com
[^3]: https://dev.heuristiclab.com
