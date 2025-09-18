import java.util.ArrayList;
import java.util.List;

public class App {
    int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        App app = new App();
        int posiciones = 5;
        List<Integer> fibonacciList = new ArrayList<>();
        for (int i = 0; i < posiciones; i++) {
            fibonacciList.add(app.fibonacci(i));
        }
        for (int i = 0; i < fibonacciList.size(); i++) {
            System.out.println("Posicion " + (i + 1) + " - " + fibonacciList.get(i));
        }
    }
}