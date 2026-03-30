import java.io.*;
import java.util.*;

public class FeedbackManager {
    private List<Feedback> feedbackList = new ArrayList<>();
    private final String FILE_NAME = "data/feedback.txt";

    public FeedbackManager() {
        loadFeedback();
    }

    public void addFeedback(Feedback fb) {
        feedbackList.add(fb);
        saveFeedback(fb);
    }

    public void viewFeedback() {
        for (Feedback fb : feedbackList) {
            fb.display();
        }
    }

    public void showAverageRating() {
        int sum = 0;
        for (Feedback fb : feedbackList) {
            sum += fb.getRating();
        }
        double avg = (double) sum / feedbackList.size();
        System.out.println("Average Rating: " + avg);
    }

    private void saveFeedback(Feedback fb) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(fb.toFileString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving feedback.");
        }
    }

    private void loadFeedback() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                feedbackList.add(Feedback.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("No previous feedback found.");
        }
    }
}