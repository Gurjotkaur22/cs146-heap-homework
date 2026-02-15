import java.util.Arrays;

public class WordFreqHeap {

    // Given class
    static class WordFreq {
        String word;
        int frequency;

        WordFreq(String word, int frequency) {
            this.word = word;
            this.frequency = frequency;
        }

        @Override
        public String toString() {
            // Easy to read when printing the heap array
            return String.format("\"%s\"(%d)", word, frequency);
        }
    }

    public static void main(String[] args) {
        // 1) Create array of WordFreq objects (exact data from prompt)
        WordFreq[] arr = {
                new WordFreq("happy", 400),
                new WordFreq("satisfied", 100),
                new WordFreq("neutral", 300),
                new WordFreq("would buy again", 200),
                new WordFreq("terrible", 160),
                new WordFreq("inconvenient", 900),
                new WordFreq("difficult to use", 100),
                new WordFreq("easy to use", 140),
                new WordFreq("would recommend to friends", 800),
                new WordFreq("visit the store", 700)
        };

        System.out.printf("Before buildMaxHeap:%n%s%n%n", Arrays.toString(arr));

        // 2) Build max-heap (bottom-up)
        buildMaxHeap(arr);

        // 3) Print heapified order
        System.out.printf("After buildMaxHeap:%n%s%n", Arrays.toString(arr));
    }

    /**
     * BUILD-MAX-HEAP (bottom-up heap construction)
     * Runs maxHeapify from the last parent down to the root.
     */
    public static void buildMaxHeap(WordFreq[] a) {
        int n = a.length;

        // last parent index = floor((n/2) - 1)
        for (int i = (n / 2) - 1; i >= 0; i--) {
            maxHeapify(a, n, i);
        }
    }

    /**
     * MAX-HEAPIFY restores max-heap property at index i,
     * assuming left and right subtrees are already heaps.
     *
     * @param a heap array
     * @param heapSize number of elements considered in heap
     * @param i index to heapify
     */
    private static void maxHeapify(WordFreq[] a, int heapSize, int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            int largest = i;

            // Compare by frequency: higher frequency => higher priority
            if (left < heapSize && a[left].frequency > a[largest].frequency) {
                largest = left;
            }
            if (right < heapSize && a[right].frequency > a[largest].frequency) {
                largest = right;
            }

            // If the current node is already the largest, done
            if (largest == i) {
                return;
            }

            // Otherwise, swap and continue heapifying down
            swap(a, i, largest);
            i = largest;
        }
    }

    private static void swap(WordFreq[] a, int i, int j) {
        WordFreq tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}