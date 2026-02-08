public class Main {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        // (3 * 4 + 5 * 7)^2
        int part1 = calc.multiply(3, 4);   // 12
        int part2 = calc.multiply(5, 7);   // 35
        int sum1  = calc.add(part1, part2); // 47
        int result1 = calc.square(sum1);    // 2209

        // (4 + 7)^2 + (8 + 3)^2
        int sum2 = calc.add(4, 7);          // 11
        int sum3 = calc.add(8, 3);          // 11
        int result2 = calc.square(sum2) + calc.square(sum3); // 242

        System.out.println("Result 1: " + result1);
        System.out.println("Result 2: " + result2);
    }
}
