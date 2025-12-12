import java.util.*;
import java.util.concurrent.*;
import java.io.*;

public class ParallelMergeSort {

    static class ParallelMergeSortTask extends RecursiveAction {   // RecursiveAction -- a task that can be executed in parallel and can split itself into subtasks recursively
        private final int[] array;
        private final int[] temp;
        private final int low, high;
        private final int threshold;

        public ParallelMergeSortTask(int[] array, int[] temp, int low, int high, int threshold) {
            this.array = array;
            this.temp = temp;
            this.low = low;
            this.high = high;
            this.threshold = threshold;
        }

        private void merge(int low, int mid, int high) {   // a function to merge 2 sorted arrays into 1
            int i = low, j = mid, k = low;
            while (i < mid && j < high) {
                if (array[i] <= array[j]) temp[k++] = array[i++];
                else temp[k++] = array[j++];
            }
            while (i < mid) temp[k++] = array[i++];
            while (j < high) temp[k++] = array[j++];
            System.arraycopy(temp, low, array, low, high - low);
        }

        @Override
        protected void compute() {
            if (high - low <= threshold) {   // for sequential calculation of small-sized arrays (proven better efficiency)
                Arrays.sort(array, low, high);
            } else {   // Parallel Merge Sort execution
                int mid = (low + high) / 2;
                ParallelMergeSortTask left = new ParallelMergeSortTask(array, temp, low, mid, threshold);
                ParallelMergeSortTask right = new ParallelMergeSortTask(array, temp, mid, high, threshold);
                invokeAll(left, right);   // starts calculations of 'left' and 'right' and waits until both are done
                merge(low, mid, high);   // merge 2 sorted arrays into 1
            }
        }
    }

    public static void writeTime(int[] sizes, double[] times, String filename) {   // write times to .csv for plotting
        try (FileWriter csv = new FileWriter(filename)) {
            for (int i = 0; i < sizes.length; i++) {
                csv.write(sizes[i] + " " + times[i] + "\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        int[] sizes = {10, 100, 10_000, 50_000, 100_000, 500_000, 1_000_000, 5_000_000, 10_000_000, 50_000_000};
        double[] times = new double[sizes.length];
        int threshold = 1024;   // smaller arrays are sorted sequentially

        for (int s = 0; s < sizes.length; s++) {
            int[] array = new int[sizes[s]];
            int[] temp = new int[sizes[s]];
            Random rand = new Random();
            for (int i = 0; i < sizes[s]; i++)
                array[i] = rand.nextInt(10_000);

            ForkJoinPool pool = new ForkJoinPool();   // automatically manages parallel execution and load balancing via 'work stealing'

            long startTime = System.nanoTime();
            pool.invoke(new ParallelMergeSortTask(array, temp, 0, sizes[s], threshold));   // parallel execution
            //Arrays.sort(array, 0, sizes[s]);   // sequential execution
            long endTime = System.nanoTime();

            times[s] = (double) (endTime - startTime) / 1e9;   // [s]
            pool.shutdown();
        }

        writeTime(sizes, times, "avgTimePar");
        // writeTime(sizes, times, "avgTimeSeq");
    }
}