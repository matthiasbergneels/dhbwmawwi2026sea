package lecture.chapter7;

public class Opera implements Bookable {

  private boolean[][] seats;

  public Opera(int rows, int seatsPerRow) {
    seats = new boolean[rows][seatsPerRow]; // default: all false
  }

  public void sing() {
    System.out.println("♪ La la la — the soprano hits the high note! ♪");
  }

  @Override
  public int freeSlots() {
    int free = 0;
    for (boolean[] row : seats) {
      for (boolean occupied : row) {
        if (!occupied) {
          free++;
        }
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
    for (int r = 0; r < seats.length && booked < slots; r++) {
      for (int s = 0; s < seats[r].length && booked < slots; s++) {
        if (!seats[r][s]) {
          seats[r][s] = true;
          booked++;
        }
      }
    }
    return true;
  }

}
