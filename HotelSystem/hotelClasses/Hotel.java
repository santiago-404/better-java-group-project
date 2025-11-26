package hotelClasses;
import java.util.*;


public class Hotel {
  private ArrayList <Floor> floorList;
  private String hotelName;
  private ArrayList <Guest> GuestList;

  public Hotel(String name){
    this.hotelName = name;
    this.floorList = new ArrayList<>();
    this.GuestList = new ArrayList<>();

    this.floorList.add(new Floor(1));
    Floor floor1 = this.floorList.get(0);
    floor1.addFloorRoom(101, 4, 2500);
    floor1.addFloorRoom(102, 4, 2500);
    floor1.addFloorRoom(103, 3, 2000);
    floor1.addFloorRoom(104, 3, 2000);

    this.floorList.add(new Floor(2));
    Floor floor2 = this.floorList.get(1);
    floor2.addFloorRoom(201, 4, 2500);
    floor2.addFloorRoom(202, 4, 2500);
    floor2.addFloorRoom(203, 3, 2000);
    floor2.addFloorRoom(204, 3, 2000);
  }

  //THOUGHT
  //maybe it should return a string message and not booleans??

  //2nd THOUGHT 
  //i just made it return bool and print strings

  //iterates through each floor and 
  //and their rooms, respectively.
  //finds the room and runs book() method of room object
  //which returns true if booking is succesfull, else false.
  public Boolean BookRoom(String name, int roomNumber, int pax, int lengthOfStayDays){
    Scanner scan = new Scanner(System.in);
    for (Floor floor : floorList) {
      if(floor.getRoom(roomNumber) != null){
        Room customerRoom = floor.getRoom(roomNumber);
        
        //should add pax parameter in bookRoom method to check if it can fit the guest capacity
        boolean roomIsAvailable = customerRoom.checkRoomAvailability(pax);

        if(roomIsAvailable == true){
          
          int guestPayable = customerRoom.getDailyRate() * lengthOfStayDays;
          System.out.println("Amount payable: " + guestPayable + " pesos for " + lengthOfStayDays + " days.");
          System.out.println("We accept half payments, half now then the rest on a later date (before or on the day halfway through your stay).");
          System.out.println();

          while (true) {
            System.out.print(">> Enter payment: ");
            int guestPayment = scan.nextInt();
            if(guestPayment < guestPayable / 2){
              System.out.println("The amount wasnt enough, we have returned your money.");
              System.out.println("Please enter the right amount. (Full or Half payment)");
              System.out.println();
              continue;
            }

            if(guestPayment >= guestPayable){
              int change = guestPayment - guestPayable;

              System.out.println("Recieved full payment, you have a change of " + change + " pesos.");
              System.out.println("Room " + roomNumber + " Booking Successful!\n");

              GuestList.add(new Guest(name, roomNumber, pax, lengthOfStayDays, 0));

              System.out.println("-------Booking Receipt-------");
              System.out.println(getGuest(name, roomNumber));
              System.out.println("---------------------------\n");

              System.out.println("Thank you for choosing to stay with us in " + this.hotelName + ". Please enjoy your stay. :>");
              customerRoom.bookRoom();
              break;
            }

            if(guestPayment >= guestPayable / 2){
              int payable = guestPayable - guestPayment;
            
              System.out.println("Recieved payment, you have remaining payable balance of " + payable + " pesos.");
              System.out.println("Room " + roomNumber + " Booking Successful!\n");

              //adds them in the guestList and prints out their booking/guest entry
              //serves as - or at least feels like - a receipt/confirmation of booking
              GuestList.add(new Guest(name, roomNumber, pax, lengthOfStayDays, payable));

              System.out.println("------Booking Receipt--------");
              System.out.println(getGuest(name, roomNumber));
              System.out.println("---------------------------\n");

              System.out.println("Thank you for choosing to stay with us in " + this.hotelName + ". Please enjoy your stay. :>");
              customerRoom.bookRoom();
              break;
            }

          }
          //ask for payment first and confirm before confirming the booking
          return true;
        }else{
          return false;
        }
      }
    }
    System.out.println("Room " + roomNumber + " does not exist.");
    return false;
  }

  public Boolean CancelBooking(String guestName, int roomNumber){

    //check if they are qualified to cancel the booking (if they acutually booked the room)
    //before trying to unbook the room

    Guest rightGuest = getGuest(guestName, roomNumber);

    if(rightGuest != null){
      System.out.println("Verifivation Successful!");
      System.out.println("You are " + rightGuest.getGuestName() + " with the booking of: ");
      System.out.println(rightGuest);

      for (Floor floor : floorList) {
        if(floor.getRoom(roomNumber) != null){
          Room customerRoom = floor.getRoom(roomNumber);
          boolean successfulCancelling = customerRoom.cancelBooking();

          if(successfulCancelling == true){
            System.out.println("\nRoom "+ roomNumber + " Cancelling Successful");
            System.out.println("Thank you and have a nice day. :> ");
            return true;
          }
        }
      }
    }
    //else
    System.out.println("\nCancellation of booking unsuccessful.");
    System.out.println("There is no guest in name of " + guestName + " that has booked room " + roomNumber);
    System.out.println("Therefore we cannot cancel this booking.");
    System.out.println("Please double check your name spelling and/or room number.");
    return false;
  
  }


  public Boolean payOffRemainingBalance(String guestName, int roomNumber, Scanner scan){
    Guest correctGuest = getGuest(guestName, roomNumber);

    if(correctGuest != null){
      int remainingBalance = correctGuest.getRemainingPayable();
      System.out.println("Your remaining balance is: " + remainingBalance);
      while(true){
        System.out.print(">> Input right amount: ");
        int balancePayment = scan.nextInt();
        
        if(balancePayment >= correctGuest.getRemainingPayable()){
          
          System.out.println("Received " + balancePayment + " pesos.");
          int change = balancePayment - correctGuest.getRemainingPayable();

          System.out.println("Transaction Successful, Your remaining balance has now been paid off.");
          System.out.println(change > 0 ? "Your change is " + change + ".\nThank you and have a nice day!" : "Thank you and have a nice day!");
          correctGuest.payOffRemainingBalance();
          return true;
        }else{
          //loop back and ask for right amount of money
          System.out.println("Payment is not enough, we have returned your initial payment.");
          System.out.println("Please input the right amount.\n");
          continue;
        }
      }
    }

    System.out.println("\nTransaction unsuccessful.");
    System.out.println("There is no guest in name of " + guestName + " that has booked room " + roomNumber);
    System.out.println("Please double check your name spelling and/or room number.\n");
    return false;
  }

  public String getHotelName(){
    return this.hotelName;
  }

  public Guest getGuest(String guestName, int roomNumber){
    for (Guest guest : GuestList) {
      if(guest.getBookedRoomNumber() == roomNumber && guest.getGuestName().equals(guestName)){
        return guest;
      }
    }
    return null;
  }

  @Override
  public String toString(){
    String stringHotel = "\n---------------- " + this.hotelName + " ----------------\n\n";
    for (Floor floor : floorList) {
      stringHotel += floor;
    }
    return stringHotel;
  }
}
