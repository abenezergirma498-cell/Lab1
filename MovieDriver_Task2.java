import java.util.Scanner;

//Task2
public class MovieDriver_Task2 {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String continueInput;
        
        do {
            // Create a new movie object
            Movie movie = new Movie();
            
            // Prompt and read movie title
            System.out.println("Enter the name of a movie");
            String title = keyboard.nextLine();
            movie.setTitle(title);
            
            // Prompt and read movie rating
            System.out.println("Enter the rating of the movie");
            String rating = keyboard.nextLine();
            movie.setRating(rating);
            
            // Prompt and read number of tickets sold
            System.out.println("Enter the number of tickets sold for this movie");
            int soldTickets = keyboard.nextInt();
            movie.setSoldTickets(soldTickets);
            
            // Print movie information using toString method
            System.out.println(movie.toString());
            
            // Clear the newline character left by nextInt()
            keyboard.nextLine();
            
            // Ask if user wants to continue
            System.out.println("Do you want to enter another? (y or n)");
            continueInput = keyboard.nextLine();
            
        } while (continueInput.equalsIgnoreCase("y"));
        
        System.out.println("Goodbye");
        keyboard.close();
    }
}