package lecture.chapter7;

public class Hotel implements PriorityBookable {

  private int roomCount;
  private int bookedRoomCount;

  public Hotel(int roomCount) {
    this.roomCount = roomCount;
    this.bookedRoomCount = 0;
  }

  public void cleanRoom(){
    System.out.println("Cleaning room...");
  }

  public int freeSlots() {
    return roomCount - bookedRoomCount;
  }

  public boolean book(int slots) {
    if(freeSlots() < slots) {
      return false;
    }
    bookedRoomCount =+ slots;
    return true;
  }

  @Override
  public boolean priorityBooking(int slots) {
    return false;
  }
}
