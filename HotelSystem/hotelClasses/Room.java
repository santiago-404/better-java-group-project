package hotelClasses;
public class Room {
  private int roomNumber;
  private boolean roomIsAvailable;
  private int capacity;
  private int dailyRate;

  public Room(int roomNumber, int capacity, int dailyRate){
    this.roomNumber = roomNumber;
    this.capacity = capacity;
    this.roomIsAvailable = true;
    this.dailyRate = dailyRate;
  }

  //checks if room is available if it is
  //then it books it and turns isAvaible into false
  //and returns true
  //else it doesnt book it and returns false

  //THOUGHT
  //I should add pax paramter, to check if it can fit int the room capacity
  public boolean bookRoom(){
    this.roomIsAvailable = false;
    return true;
  }

  public boolean checkRoomAvailability(int pax){
    if(this.roomIsAvailable == true && pax <= this.capacity){
      System.out.println("Room " + roomNumber + " is available and can accomodate "+ pax + " people.");
      return true;
    }

    if(this.roomIsAvailable == false){
      System.out.println("Room " + roomNumber + " is already booked, please choose another one.");
    }

    if(pax > this.capacity){
      System.out.println("Room " + roomNumber + "'s capacity of (" + this.capacity + ") cannot accomodate your group of " + pax + " people");
    }

    return false;
  }
  

  //checks if it is booked, then unbooks it
  //and returns true
  //else returns false
  public boolean cancelBooking(){
    if(this.roomIsAvailable == false){
      this.roomIsAvailable = true;
      return true;
    }else{
      return false;
    }
  }

  public int getRoomNumber(){
    return this.roomNumber;
  }

  public int getDailyRate(){
    return this.dailyRate;
  }

  public int getRoomCapacity(){
    return this.capacity;
  }

  public boolean getAvailability(){
    return this.roomIsAvailable;
  }

  @Override
  public String toString(){
    return "Room number: " + this.roomNumber + " | Capacity: " + this.capacity + " | Daily Rate: " + this.dailyRate +" | " + (this.roomIsAvailable == true ? "Available" : "Booked");
  }
  
}