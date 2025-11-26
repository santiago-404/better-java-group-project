import hotelClasses.*;
import java.util.*;

public class HotelSystem {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    Hotel myHotel = new Hotel("North Star Hotel");


    //loop until user exits
    while(true){
      System.out.println("\n|----------------------------------------------------|\n");
      System.out.println("Welcome to " + myHotel.getHotelName() + "'s Hotel Management System!\n");
      System.out.println("Options: ");
      System.out.println("    1. View & Book Rooms");
      System.out.println("    2. Cancel a Booking");
      System.out.println("    3. Pay Remaining Balance");
      System.out.println("    4. Exit");
      System.out.print("    >> Enter choice: ");
      int user_choice1 = scan.nextInt();

      switch (user_choice1) {
        case 1:
          while (true) {
            System.out.println("\n-------------------Booking Menu-------------------");
            System.out.println(myHotel);
            System.out.println("Options: ");
            System.out.println("    1. Book a Room");
            System.out.println("    2. Exit");
            System.out.print("    >> Enter choice: ");
            int user_choice2 = scan.nextInt();
            //for extra space
            System.out.println();
            
            if(user_choice2 == 1){

              //ask for name, room number, pax, length of stay in days
              scan.nextLine();
              System.out.print(">> Enter Name: ");
              String guestName = scan.nextLine();

              System.out.print(">> Enter guest pax: ");
              String stringGuestPax = scan.next();
              int guestPax = Integer.parseInt(stringGuestPax);

              System.out.print(">> Enter length of stay in day(s): ");
              int lengthOfStayDays = scan.nextInt();

              //ask for room number
              //repeat until booking is successful
              while (true) {
                System.out.print(">> Enter desired room's number: ");
                int customerRoomNumber = scan.nextInt();

                //extra space after input
                System.out.println();
                boolean result = myHotel.BookRoom(guestName, customerRoomNumber, guestPax, lengthOfStayDays);
                
                if (result == true) {
                  break;
                }else{
                  //BookRoom() method shows an error message, room already booked or room number does not exist.
                  continue;
                }
              }
              System.out.println(myHotel);
              //booking successful so break out
              //of the line 23 while loop
              //if we remove this break, then after the booking is successful
              //the program again shows the booking menu which includes the lsit of rooms and floors
              //which will show their room marked as booked
              //which i think is good user experience and serves as confirmation for their booking, right?
              break;
            }else if(user_choice2 == 2){
              break;
            }else{
              System.out.println(">> Please enter a valid number.\n");
              continue;
            }
          }
          //break out of the switch case
          break;
        case 2:
          System.out.println("\n------------------Booking Cancelling Menu------------------ \n");
          
          System.out.println("We have to verify if you are one of our guest's before we can cancel a booking.");
          System.out.println("Please make sure to type the right room number, and name of the guest that made the booking.");

          scan.nextLine();

          System.out.print(">> Enter name: ");
          String guestName = scan.nextLine();

          System.out.print(">> Enter Room Number: ");
          String stringRoomNumber = scan.nextLine();
          int roomNumber = Integer.parseInt(stringRoomNumber);

          //break if input is one of the rooms that dont exxist: 
          //- less than 101
          //- greater than 104 and less than 201
          //- greater than 204
          if(roomNumber < 101 || roomNumber > 104 && roomNumber < 201 || roomNumber > 204){
            System.out.println("Room " + roomNumber + " does not exist.");
            System.out.println("Please make sure your inputs are correct.");
            break;
          }

          //for extra space after user input
          myHotel.CancelBooking(guestName, roomNumber);
          break;
        case 3:
          System.out.println("----------Remaining Balance Payoff----------\n");
          
          scan.nextLine();

          while (true) {

            System.out.print(">> Enter name: ");
            String guestName1 = scan.nextLine();

            System.out.print(">> Enter Room Number: ");
            String stringRoomNumber1 = scan.nextLine();
            int roomNumber1 = Integer.parseInt(stringRoomNumber1);

            if(roomNumber1 < 101 || roomNumber1 > 104 && roomNumber1 < 201 || roomNumber1 > 204){
            System.out.println("Room " + roomNumber1 + " does not exist.");
            System.out.println("Please make sure your inputs are correct.");
            break;
            }
            
            boolean result = myHotel.payOffRemainingBalance(guestName1, roomNumber1, scan);
            if (result == true) {
              break;
            }else{
              continue;
            }
          }
          
          break;
        case 4:
          System.out.println("\n>> Thank you, please comeback again! :>");
          return;
        default:
          System.out.println(">> Please enter a valid number.");
          continue;
      }
      
    }
  }
}
