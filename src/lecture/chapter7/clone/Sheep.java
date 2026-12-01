package lecture.chapter7.clone;

public class Sheep implements Cloneable {

  private String name;

  public int getAge() {
    return age;
  }

  public String getName() {
    return name;
  }

  private int age;

  public Sheep(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public Sheep clone() throws CloneNotSupportedException {
    Sheep clonedSheep = (Sheep)super.clone();
    clonedSheep.name = "[cloned] " + this.name;
    clonedSheep.age = 0;
    return clonedSheep;
  }

  @Override
  public String toString() {
    return "Sheep{" +
      "name='" + name + '\'' +
      ", age=" + age +
      "} " + super.toString();
  }

  public void setName(String name) {
    this.name = name;
  }
}
