import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main1 {
    static void main() {

        ExecutorService executorService = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 100; i++) {
            executorService.execute(() -> {
                Employee employee = Employee.getInstance();
                System.out.println(System.identityHashCode(employee));
            });
        }
    }
}
