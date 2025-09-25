import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    // Ensure scanner gets closed when program exits, regardless of whether an exception occurred
    try (Scanner scanner = new Scanner(System.in)) {
      // Get age
      System.out.print("How old are you? ");
      int age = scanner.nextInt();
      scanner.nextLine(); // Flush newline

      // Display verse based on age
      if (age <= 12) {
        System.out.println(
          "Children, obey your parents in the Lord, for this is right. (Ephesians 6:1 ESV)"
        );
      } else if (age <= 17) {
        System.out.println("I write to you, young men,");
        System.out.println("because you are strong,");
        System.out.println("and the word of God abides in you,");
        System.out.println("and you have overcome the evil one.");
        System.out.println("1 John 2:14 (ESV)");
      } else if (age <= 60) {
        System.out.println("The LORD bless you and keep you");
        System.out.println(
          "the LORD make his face to shine upon you and be gracious to you;"
        );
        System.out.println(
          "the LORD lift up his countenance upon you and give you peace."
        );
        System.out.println("Numbers 6:24-26 ESV");
      } else {
        System.out.println(
          "I have fought the good fight, I have finished the race, I have kept the faith. 2 Timothy 4:7 (ESV)"
        );
      }

      System.out.println();

      // Get life status
      System.out.print("How are you doing today? ");
      String status = scanner.nextLine().strip().toUpperCase();

      // Display message based on response
      if (status.equals("WELL") || status.equals("GOOD")) {
        System.out.println("That's great!");
      } else {
        System.out.println("OK, well, I hope you'll have a good next week.");
      }

      if (status.equals("GOOD")) {
        System.out.println(
          "Oh, by the way, grammatically speaking, the correct response is \"well\"."
        );
      }
    }
  }
}
