package lecture.chapter6;

public final class Dog extends Animal {

  private String breed;

  public Dog(String name, float weight, float height, String breed) {
    super(name, weight, height);

    this.breed = breed;
  }

  @Override
  public void eat(){
    System.out.println("Der Hund " + getName() + " frisst Fleisch! *mampfmampf*" );
  }

  @Override
  public void breathe(){
    System.out.println("Der Hund " + getName() + " atmet! *hechel*");
  }

  /* --> Methode ist final in Animal und kann nicht überschrieben werden
  public void move(){

  }
   */

  public void bark(){
    System.out.println("Der Hund " + this.getName() + " bellt! *wuff*");
  }

  public String getBreed() {
    return breed;
  }

  public void setBreed(String breed) {
    this.breed = breed;
  }

  @Override
  public String toString() {
    return super.toString() + " Rasse: " + breed;
  }
}
