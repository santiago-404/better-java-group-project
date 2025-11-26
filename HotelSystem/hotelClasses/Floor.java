package hotelClasses;
import java.util.*;

public class Floor {
  private int floorNumber;
  private ArrayList <Room> floorRoomList;
  
  public Floor(int floorNumber){
    this.floorNumber = floorNumber;
    this.floorRoomList = new ArrayList<>();
  }

  public void addFloorRoom(int roomNumber, int capacity, int costPerDay){
    floorRoomList.add(new Room(roomNumber, capacity, costPerDay));
  } 

  public Room getRoom(int roomNumber){
    for (Room room : floorRoomList) {
      if(room.getRoomNumber() == roomNumber){
        return room;
      }
    }
    return null;
  }

  @Override
  public String toString(){
    String stringFloorRoomList = "Floor " + this.floorNumber + "\n";
    for (Room room : floorRoomList) {
      stringFloorRoomList += "    " + room + "\n";
    }

    return stringFloorRoomList;
  }
}
