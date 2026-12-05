package task1;

public class Main {

    public static void main (String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);
        int b = calc.minus.apply(1, 1);

        /*
         * ПРИЧИНА ОШИБКИ:
         * В следующей строке происходит деление 'a' на 'b' (3 / 0).
         * В Java деление целых чисел (Integer) на 0 запрещено и приводит к падению программы
         * с ошибкой java.lang.ArithmeticException: / by zero.
         *
         * СПОСОБ РЕШЕНИЯ:
         * Проверять делитель (y == 0) непосредственно внутри лямбда-выражения devide (реализовано в Calculator).
         */

        int c = calc.devide.apply(a, b);

        calc.println.accept(c);
    }
}
