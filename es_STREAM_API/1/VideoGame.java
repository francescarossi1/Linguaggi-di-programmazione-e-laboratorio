class VideoGame {
    private String title;
    private String studio;
    private String genre;
    private double price;
    private int estimatedHours;

    public VideoGame(String title, String studio, String genre, double price, int estimatedHours) {
        this.title = title;
        this.studio = studio;
        this.genre = genre;
        this.price = price;
        this.estimatedHours = estimatedHours;
    }

    public String getTitle() { return title; }
    public String getStudio() { return studio; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }
    public int getEstimatedHours() { return estimatedHours; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s - €%.2f - %d ore", title, studio, genre, price, estimatedHours);
    }
}
