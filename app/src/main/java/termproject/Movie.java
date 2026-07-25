package termproject;

public class Movie {
    private String title;
    private int imageResId;
    private String description;
    private float rating;

    public Movie(String title, int imageResId, String description, float rating) {
        this.title = title;
        this.imageResId = imageResId;
        this.description = description;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getDescription() {
        return description;
    }

    public float getRating() {
        return rating;
    }
}
