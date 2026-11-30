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

    // Upcast
    Animal myAnimal = myDog;

    myAnimal.move();
    //myAnimal.bark();

    // Downcast
    Dog newDogReference = (Dog)myAnimal;

    newDogReference.eat();
    newDogReference.breathe();
    newDogReference.move();
    newDogReference.bark();

    Animal[] shelter = new Animal[5];
    // Upcast
    shelter[0] = myDog;
    shelter[1] = myBird;
    shelter[2] = new Dog("Beethoven", 50f, 60f, "Bernardiener");
    shelter[3] = new Bird("Kautzi", 0.5f, 0.2f, true);
    shelter[4] = new Bird("Kowolski", 0.8f, 0.8f, false);

    System.out.println("Tiere fit halten:");
    for(Animal currentAnimal : shelter){
      currentAnimal.move();
      currentAnimal.eat();
      currentAnimal.breathe();

      if(currentAnimal instanceof Dog){
        // Downcast
        Dog currentDog = (Dog)currentAnimal;
        currentDog.bark();
      }

    }

    Object myObject = myDog;

    System.out.println(myObject.toString());

  }

}
