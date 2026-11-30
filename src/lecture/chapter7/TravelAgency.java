package lecture.chapter7;

public class TravelAgency {

  public static void main(String[] args) {

    Airplane lufthansaPlane = new Airplane(80);
    Hotel marriotHotel = new Hotel(50);
    Opera fancyOpera = new Opera(10, 50);

    Bookable[] bookableEntities =  new Bookable[3];
    // Upcast
    bookableEntities[0] = marriotHotel;
    bookableEntities[1] = fancyOpera;
    bookableEntities[2] = lufthansaPlane;

    for(Bookable bookable : bookableEntities) {
      System.out.println("Freie Plätze: " + bookable.freeSlots());
      boolean reserved = bookable.reserve(100);
      System.out.println("100 Plätze reserviert: " + reserved);
      boolean booked = bookable.book(10);

      if(booked) {
        System.out.println("Buchung von 10 Plätzen erfolgreich! Verbleibende Plätze: " + bookable.freeSlots());
      }else{
        if(bookable instanceof PriorityBookable currentPriorityBookable) {
          currentPriorityBookable.priorityBooking(10);
        }
      }

      if(bookable instanceof Opera currentOpera) {
        currentOpera.sing();
      }

    }



  }
}
