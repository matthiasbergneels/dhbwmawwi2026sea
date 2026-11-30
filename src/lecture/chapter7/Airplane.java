package lecture.chapter7;

import java.io.Serial;
import java.io.Serializable;

public class Airplane implements Bookable, Serializable, Comparable<Airplane> {

  private boolean[] occupiedSeats;

  public Airplane(int seatCount) {
    occupiedSeats = new boolean[seatCount];
  }

  public void fly(){
    System.out.println("Und ich flieg flieg flieg *sing*");
  }

  @Override
  public int freeSlots() {
    int free = 0;
    for (boolean occupied : occupiedSeats) {
      if (!occupied) {
        free++;
      }
    }
    return free;
  }

  @Override
  public boolean book(int slots) {
    if (freeSlots() < slots) {
      return false;
    }
    int booked = 0;
    for (int i = 0; i < occupiedSeats.length && booked < slots; i++) {
      if (!occupiedSeats[i]) {
        occupiedSeats[i] = true;
        booked++;
      }
    }
    return true;
  }

  @Override
  public int compareTo(Airplane o) {
    return 0;
  }
}
