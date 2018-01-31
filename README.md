# Composite in Kotlin

**Pattern type:** Structural (GoF).

Files and directories implement the same size operation. A directory sums the sizes of its children recursively.

## Design tradeoff

A client can query any tree node uniformly. Computing totals repeatedly traverses the tree.

## Big O complexity

For n nodes and height h, directory size uses O(n) time and O(h) call-stack space.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc CompositeExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar CompositeExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
12
```
