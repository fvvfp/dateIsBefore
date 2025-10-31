public class Main {
   public static void main(String[] args) {
      
      System.out.println(dateIsBefore(6, 3, 9, 20));
      System.out.println(dateIsBefore(10, 1, 2, 25));
      System.out.println(dateIsBefore(8, 15, 8, 15));
      System.out.println(dateIsBefore(8, 15, 8, 16));
      
   }
    
   public static boolean dateIsBefore(int m1, int d1, int m2, int d2)  /*throws InvalidDateException*/ {
      //if (d1 < minDaysInMonth(m1) || d2 < minDaysInMonth(m2)) throw new InvalidDateException("Invalid date.");
      if (m1 < m2) return true;
      if (m1 == m2 && d1 < d2) return true;
      return false;
   }
   
   public static int minDaysInMonth(int month_) {
      if (month_ == 2) return 28;
      int month = (month_ <= 7) ? month_ : month_ + 1;
      return (month % 2 == 0) ? 30 : 31;
   }
   
}

// class InvalidDateException extends Exception {
//    public InvalidDateException(String message) {
//       super(message);
//    }
// }
