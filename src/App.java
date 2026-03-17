import java.util.concurrent.ForkJoinPool;

public class App {
    static void main() {

        int n = 200_000_000;
        double[] array2 = new double[n];

        for (int i = 0; i < n; i++) {
            array2[i] = Math.random();
        }
        long start = System.currentTimeMillis();


        ForkJoinPool forkJoinPool = new ForkJoinPool();
        Counter counter = new Counter(array2, 0, array2.length);

        forkJoinPool.invoke(counter);
        int join = counter.join();
        System.out.println("Count: " + join);
        long end = System.currentTimeMillis();

        long start2 = System.currentTimeMillis();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (array2[i] > 0.5) {
                count++;
            }
        }
        System.out.println("Count: " + count);
        long end2 = System.currentTimeMillis();
        System.out.println("Time forkJoinPool : " + (end - start) + " ms");
        System.out.println("Time simple : " + (end2 - start2) + " ms");
    }
}
