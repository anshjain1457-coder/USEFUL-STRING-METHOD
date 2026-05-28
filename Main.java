public class Main{
  public static void main(String[] args){

      // First Original String
      String name = "Ansh jain";

      // 1)length Method
      int length = name.length();
      System.out.println("1} Length Method: " + length);


      // 2) charAt Method
      char charAt = name.charAt(2);
      System.out.println("2} charAt Method: " + charAt);


      // 3) indexOf Method
      int indexOf = name.indexOf("j");
      System.out.println("3} indexOf Method: " + indexOf);


      // 4) lastIndexOf Method
      int lastIndexOf = name.lastIndexOf("a");
      System.out.println("4} lastIndexOf Method: " + lastIndexOf);


      // 5) trim Method
      name = name.trim();
      System.out.println("5} trim Method: " + name);


      // 6) substring Method
      String substring = name.substring(0 ,4);
      System.out.println("6} substring Method: " + substring);


      // 7) toUpperCase Method
      String toUpperCase = name.toUpperCase();
      System.out.println("7} toUpperCase Method: " + toUpperCase);


      // 8) toLowerCase Method
      String toLowerCase = name.toLowerCase();
      System.out.println("8} toLowerCase Method: " + toLowerCase);

      
      // 9) contains Method (true/false)
      String fav = "I like Java";
      System.out.println(fav.contains("9} contains Mathod: " + "Java"));


      // 10) equal Method (true/false)
      String fruit1 = "APPLE";
      String fruit2 = "apple";
      System.out.println("10} equal Method: " + fruit1.equals(fruit2));

      
      // 11) equalsIngnoreCase Methos (true/false)
      System.out.println("11} equalIngnoreCase: " +fruit1.equalsIgnoreCase(fruit2));


      // 12) replace Method 
      fav = fav.replace("Java" , "C++");
      System.out.println("12} replace Method: " + fav);
      
      
      // 13) startsWith Method (true/false)
      String favq = "I am a Boy";
      boolean bool1 = favq.startsWith("I");
      System.out.println("13} startsWith Method: " + bool1);


      // 14) endsWith Method (true/false)
      boolean bool2 = favq.endsWith("Boy");
      System.out.println("14} endsWith Method: " + bool2);


      // 15) isEmpty method (true/false)
      System.out.println("16} isEmpty Method: " + favq.isEmpty());


      // 16) split Methods (little bit diffcult)
      String text = "Apple,Banana,Mango,Watermelon,Jackfruit,Blackberry,Grapes,Kiwi,";
      String[] fruits = text.split(",");
      for(String fruit : fruits){
        System.out.println("16} split Method: " + fruit);
      }

      //These are some useful String Methods which are used in app and many other thing.
      // The 9, 10, 11, 13, 14, 15, will give the boolean value( true/false).

    }
}
