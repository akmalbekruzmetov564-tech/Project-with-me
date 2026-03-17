import java.util.concurrent.RecursiveTask;

public class Counter extends RecursiveTask<Integer> {

    private double[] array;
    private int from;
    private int to;
    private double limit = 1000;
    // yoki n*0.001 desak ham bo'ladi yoki constructordan kirib keladigan ham qilish mumkin

    public Counter(double[] array, int from, int to) {
        this.array = array;
        this.from = from;
        this.to = to;
    }

    @Override
    protected Integer compute() {
        if (to - from <= limit) {
            int count = 0;
            for (int i = from; i < to; i++) {
                if (array[i] > 0.5) {
                    count++;
                }
            }
            return count;
        } else {
            int middle = from +(to - from) / 2;
            Counter left = new Counter(array, from, middle);
            Counter right = new Counter(array, middle, to);
            invokeAll(left, right);
            return left.join() + right.join();
        }
    }
}
