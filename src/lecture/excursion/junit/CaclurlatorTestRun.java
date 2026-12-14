package lecture.excursion.junit;

public class CaclurlatorTestRun {

  static void main(String[] args) {

    Calculator calc = new Calculator();

    double result = calc.add(1,2);

    System.out.println("1 + 2 = " + result);
  }
}
