import java.util.Arrays;

public class Experiment {
    private final Sorter sorter;
    private final Searcher searcher;

    private final int[] sizes = {10, 100, 1000};

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();
        long start = System.nanoTime();

        if ("basic".equalsIgnoreCase(type)) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        return System.nanoTime() - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        int[] copy = arr.clone();
        long start = System.nanoTime();
        searcher.search(copy, target);
        return System.nanoTime() - start;
    }

    public void runAllExperiments() {
        System.out.println("=== Sorting and Searching Benchmark ===\n");

        for (int size : sizes) {
            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = randomArray.clone();
            Arrays.sort(sortedArray);

            long bubbleRandom = measureSortTime(randomArray, "basic");
            long mergeRandom = measureSortTime(randomArray, "advanced");
            long bubbleSorted = measureSortTime(sortedArray, "basic");
            long mergeSorted = measureSortTime(sortedArray, "advanced");

            int existingTarget = sortedArray[size / 2];
            int missingTarget = 15000 + size;

            long searchHit = measureSearchTime(sortedArray, existingTarget);
            long searchMiss = measureSearchTime(sortedArray, missingTarget);

            System.out.println("Array size: " + size);
            System.out.println("Sort (random input):");
            System.out.println("  Basic Sort  (Bubble):    " + bubbleRandom);
            System.out.println("  Advanced    (Merge):     " + mergeRandom);

            System.out.println("Sort (already sorted input):");
            System.out.println("  Basic Sort  (Bubble):    " + bubbleSorted);
            System.out.println("  Advanced    (Merge):     " + mergeSorted);

            System.out.println("Binary Search on sorted input:");
            System.out.println("  Hit (target=" + existingTarget + "):   " + searchHit);
            System.out.println("  Miss (target=" + missingTarget + "):  " + searchMiss);
            System.out.println();

            if (size == sizes[0]) {
                System.out.println("Sample array (before sort), size=" + size + ":");
                sorter.printArray(randomArray);
                int[] demoSorted = randomArray.clone();
                sorter.advancedSort(demoSorted);
                System.out.println("Sample array (after Merge sort):");
                sorter.printArray(demoSorted);
                System.out.println();
            }
        }
    }
}
