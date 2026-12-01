package lecture.chapter7.nameconflict;

public interface Bable {

  default void printSomethingStupid(){
    System.out.println("Bable - something stupid.");
  }
}
