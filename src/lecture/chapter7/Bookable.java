package lecture.chapter7;

public interface Bookable {

  int MAX_BOOKING_COUNT = 50;

  int freeSlots();
  boolean book(int slots);
  default boolean reserve(int slots){
    return false;
  };

}
