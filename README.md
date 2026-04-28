# Assignment 3: Sorting and Searching Analysis

## What I Chose

For this assignment I chose the simplest algorithms in each required category:

- Basic sorting: **Bubble Sort**
- Advanced sorting: **Merge Sort**
- Searching: **Binary Search**

I kept the implementation minimal and easy to explain, because the main goal is to clearly show the logic and compare behavior.

## Project Structure

I created the files exactly in the required form:

- [src/Sorter.java](assignment-3-sortings/src/Sorter.java) - sorting operations and array generation
- [src/Searcher.java](/assignment-3-sortings/src/Searcher.java) - searching operations
- [src/Experiment.java](assignment-3-sortings/src/Experiment.java) - experiments and timing
- [src/Main.java](assignment-3-sortings/src/Main.java) - program entry point
- [docs/results/experiment-output.txt](assignment-3-sortings/docs/results/experiment-output.txt) - sample run output

## Implemented Methods

In `Sorter` I implemented:

- `void basicSort(int[] arr)` using **Bubble Sort**
- `void advancedSort(int[] arr)` using **Merge Sort**
- `void printArray(int[] arr)` for readable output
- `int[] generateRandomArray(int size)` to create random data

In `Searcher` I implemented:

- `int search(int[] arr, int target)` using **Binary Search**

In `Experiment` I implemented:

- `long measureSortTime(int[] arr, String type)`
- `long measureSearchTime(int[] arr, int target)`
- `void runAllExperiments()` to run all required tests

I used `System.nanoTime()` for timing.

## How the Algorithms Work

### Bubble Sort (simple and clear)

I scan adjacent pairs and swap if the left value is larger. The largest elements "bubble" to the end in each pass. I repeat passes until sorted. I also reduced the inner loop range after each pass because the end of the array is already in place.

- Time complexity: average/worst **O(n^2)**, best **O(n)** when already mostly sorted
- Space complexity: **O(1)**
- Stable: **Yes**

### Merge Sort (divide and conquer)

I split the array into halves recursively until each part has one element, then merge sorted halves back into one sorted array.

- Time complexity: **O(n log n)**
- Space complexity: **O(n)**
- Stable: **Yes**

### Binary Search

I first rely on a sorted array. I compare the middle value with `target` and discard half of the range each step.

- Time complexity: **O(log n)**
- Space complexity: **O(1)** (iterative version)
- Requirement: works correctly only on sorted data

## Experiment Setup

I run experiments for 3 array sizes:

- 10
- 100
- 1000

For each size I test:

- Random array
- Already sorted array
- Basic sort and advanced sort timing
- Search timing for one existing and one missing target

I print results in nanoseconds for each run.

## Results (sample run)

I store one full run in `docs/results/experiment-output.txt`. A typical output looks like this:

```text
=== Sorting and Searching Benchmark ===
Array size: 10
Sort (random input):
  Basic Sort  (Bubble):    6042
  Advanced    (Merge):     4375
Sort (already sorted input):
  Basic Sort  (Bubble):    375
  Advanced    (Merge):     1666
Binary Search on sorted input:
  Hit (target=4224):   1333
  Miss (target=15010):  334
...
```

I also keep terminal screenshots in `docs/screenshots/` for proof.

## Analysis and Conclusions

### What is faster

For random data, Merge Sort is faster as n grows because it has better growth behavior (`O(n log n)` vs `O(n^2)`).

### How size affects performance

Bubble Sort gets much slower much earlier, while Merge Sort grows much more smoothly.

### Random vs sorted input

Bubble Sort is much faster on sorted input because each pass does almost no swaps. On random input, it is much slower.

### Complexity vs practical results

The measured behavior matches the expected complexity classes:

- Bubble Sort near quadratic for random inputs
- Merge Sort logarithmic-linear
- Binary Search logarithmic

### Why Binary Search needs sorting

Without sorting I cannot safely discard half of the search space, so the result can be wrong.

## Reflection

I observed that complexity theory becomes very visible with even small experiments: two algorithms that are both correct can have very different runtime behavior as n increases.
