package lecture.chapter7;

public interface PriorityBookable extends Bookable {

  int PRIO_1 = 1;
  int PRIO_2 = 2;
  int PRIO_3 = 3;

  boolean priorityBooking(int slots);
}
