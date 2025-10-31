public class Grader {
   public static void main(String[] args) {
      System.out.println(grade("EasyPeasy", "black"));
      System.out.println(grade("APeace", "white"));
      System.out.println(grade("WhirledPeas", "white"));
      System.out.println(grade("Oscar", "red"));
      System.out.println(grade("Amy", "white"));
      System.out.println(grade("Ben", "blue"));
   }
   
   public static int grade(String username, String shoeColor) {
      int score = 0;
      String vowels = "aeiouAEIOU";
      if (vowels.contains(username.substring(0, 1)) && !shoeColor.equals("white"))
         score += 50;
      if (username.codePointAt(username.length()-1) < 105 || !shoeColor.equals("white"))
         score += 3000;
      return score;
   }

}
