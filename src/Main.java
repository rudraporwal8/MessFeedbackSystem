import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FeedbackManager manager = new FeedbackManager();

        while (true) {
            System.out.println("\n==== Mess Feedback System ====");
            System.out.println("1. Student - Give Feedback");
            System.out.println("2. Admin - View Feedback");
            System.out.println("3. Admin - Average Rating");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Rating (1-5): ");
                int rating = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Comment: ");
                String comment = sc.nextLine();

                Feedback fb = new Feedback(name, rating, comment);
                manager.addFeedback(fb);
            }
            else if (choice == 2 || choice == 3) {
                System.out.print("Enter Admin Password: ");
                String password = sc.nextLine();

                if (password.equals("admin123")) {
                    if (choice == 2) {
                        manager.viewFeedback();
                    } else {
                        manager.showAverageRating();
                    }
                } else {
                    System.out.println("Wrong password!");
                }
            }
            else if (choice == 4) {
                break;
            }
        }
    }
}