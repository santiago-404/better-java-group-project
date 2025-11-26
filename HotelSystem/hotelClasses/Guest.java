package hotelClasses;

public class Guest {
  private String guestName;
  private int bookedRoomNumber;
  private int pax;
  private int lengthOfStayDays;
  private int remainingPayable;

  public Guest(String name, int roomNumber, int pax, int lengthOfStayDays, int remainingPayable){
    this.guestName = name;
    this.bookedRoomNumber = roomNumber;
    this.pax = pax;
    this.lengthOfStayDays = lengthOfStayDays;
    this.remainingPayable = remainingPayable;
  }

  public String getGuestName() {
    return this.guestName;
  }

  public int getBookedRoomNumber() {
    return this.bookedRoomNumber;
  }

  public int getRemainingPayable() {
    return remainingPayable;
  }

  public void payOffRemainingBalance(){
    this.remainingPayable = 0;
  }

  @Override
  public String toString(){
    return "Room " + this.bookedRoomNumber + "\n" + "   Guest Name: " + this.guestName + "\n  " + " Pax: " + this.pax + "\n  " + " Length Of Stay: " + this.lengthOfStayDays + " Days\n   " + "Payable Balance: " + (this.remainingPayable == 0? " None" : this.remainingPayable);
  }
}
