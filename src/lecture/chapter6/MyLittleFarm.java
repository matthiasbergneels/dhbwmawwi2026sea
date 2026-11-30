package lecture.chapter6;

public class MyLittleFarm {

  public static void main(String[] args) {

    /* --> Animal ist abstract und kann nicht instanziiert werden
    Animal myAnimal = new Animal("Theo", 56.0f, 60.0f);

    myAnimal.eat();
    myAnimal.breathe();
    myAnimal.move();
    // myAnimal.bark(); --> nur in Dog definiert

    System.out.println("Mein Tier: " + myAnimal);
     */

    Dog myDog = new Dog("Bello", 34.0f, 64.f, "Schäferhund");

    myDog.eat();
    myDog.breathe();
    myDog.move();
    myDog.bark();

    System.out.println("Mein Hund: " + myDog);

    Bird myBird = new Bird("Tweety", 0.1f, 10.f, true);

    myBird.eat();
    myBird.breathe();
    myBird.move();
    myBird.tweet();

    System.out.println("Mein Bird: " + myBird.toString());

  }

}
