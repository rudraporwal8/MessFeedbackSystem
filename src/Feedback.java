public class Feedback {
    private String name;
    private int rating;
    private String comment;

    public Feedback(String name, int rating, String comment) {
        this.name = name;
        this.rating = rating;
        this.comment = comment;
    }

    public String toFileString() {
        return name + "," + rating + "," + comment;
    }

    public static Feedback fromFileString(String line) {
        String[] parts = line.split(",");
        return new Feedback(parts[0], Integer.parseInt(parts[1]), parts[2]);
    }

    public void display() {
        System.out.println("Name: " + name +
                " | Rating: " + rating +
                " | Comment: " + comment);
    }

    public int getRating() {
        return rating;
    }
}