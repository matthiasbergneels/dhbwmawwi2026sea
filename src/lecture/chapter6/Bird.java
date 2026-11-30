package lecture.chapter6;

public class Bird extends Animal{

  private boolean canFly;

  public Bird(String name, float weight, float height, boolean canFly) {
    super(name, weight, height);

    this.canFly = canFly;
  }

  @Override
  public void eat(){
    super.eat();
    System.out.println("- Körner *pickpick*");
  }

  public void tweet(){
    System.out.println("Der Vogel " + this.getName() + " zwitschert! *fiepfiep*");
  }

  @Override
  public void breathe(){
    System.out.println("Der Vogel " + getName() + " atmet! *keine Ahnung*");
  }

}
