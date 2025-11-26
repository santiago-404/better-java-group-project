import hotelClasses.*;
import javax.swing.JOptionPane;
public class roomTest {

  public static void main(String[] args) {
    
    Hotel myHotel = new Hotel("Lilies Hotel");

   
    System.out.println(myHotel);

    System.out.println(myHotel.BookRoom(204));
    System.out.println(myHotel);
    System.out.println(myHotel.BookRoom(206));;
    System.out.println(myHotel);
    System.out.println(myHotel.CancelBooking(201));;
    System.out.println(myHotel);


    Guest guest1 = new Guest("Abraham B. Santiago", 201, 4, 14);

    System.out.println(guest1);
  }
}
