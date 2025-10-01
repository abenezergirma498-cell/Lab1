import java.util.Scanner;

//Task1
public class MovieDriver_Task1 {

    public static void main(String[] args) {
        // Create a new object of type Scanner that reads from the keyboard
        Scanner keyboard = new Scanner(System.in);
        
        // Create a new movie object
        Movie movie = new Movie();
        
        // Prompt the user to enter the title of a movie
        System.out.println("Enter the name of a movie");
        // Read in the line that the user types
        String title = keyboard.nextLine();
        // Set the title in the movie object
        movie.setTitle(title);
        
        // Prompt the user to enter the movie's rating
        System.out.println("Enter the rating of the movie");
        // Read in the line that the user types
        String rating = keyboard.nextLine();
        // Set the rating in the movie object
        movie.setRating(rating);
        
        // Prompt the user to enter the number of tickets sold at a theater
        System.out.println("Enter the number of tickets sold for this movie");
        // Read in the integer that the user types
        int soldTickets = keyboard.nextInt();
        // Set the number of tickets sold in the movie object
        movie.setSoldTickets(soldTickets);
        
        // Print out the information using the movie's toString method
        System.out.println(movie.toString());
        
        System.out.println("Goodbye");
        keyboard.close();
    }
}