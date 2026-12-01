package lecture.chapter7.nameconflict;

public class StupidConflictClass implements Aable, Bable{


  @Override
  public void printSomethingStupid() {
    Aable.super.printSomethingStupid();
    Bable.super.printSomethingStupid();
  }
}
