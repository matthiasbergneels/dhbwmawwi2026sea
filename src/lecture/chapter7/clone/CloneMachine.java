package lecture.chapter7.clone;

public class CloneMachine {

  public static void main(String[] args) throws CloneNotSupportedException {

    Sheep dolly = new Sheep("Dolly", 4);

    Sheep dollyClone = dolly.clone();

    System.out.println("Original: " + dolly);
    System.out.println("Clone: " + dollyClone);

    dollyClone.setName("Dolly - Cloned");

    System.out.println("Original: " + dolly);
    System.out.println("Clone: " + dollyClone);


  }
}
