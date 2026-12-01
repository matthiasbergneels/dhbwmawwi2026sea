package lecture.chapter7.nameconflict;

public interface Aable {

  default void printSomethingStupid(){
    System.out.println("Aable - something stupid.");
  }

}
