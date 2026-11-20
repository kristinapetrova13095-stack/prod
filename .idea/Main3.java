public class Main3 {
    static class MathUtils {
        public static int add(int a, int b) {
            return a + b;
        }
    }
    static class Counter {
        static int count = 0;
        Counter() {
            count++;
        }
    }
    static class Constants {
        static final double PI = 3.14159;
    }
    public static void main(String[] args) {
        int sum = MathUtils.add(7, 5);
        System.out.println("Сумма чисел 7 и 5: " + sum);
        new Counter();
        new Counter();
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        System.out.println("Создано объектов Counter: " + Counter.count);
        double radius = 4.0;
        double area = Constants.PI * radius * radius;
        System.out.println("Площадь круга с радиусом " + radius + ": " + area);
    }
}
