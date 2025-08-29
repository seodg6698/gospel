package gospelWeb.model;

import java.util.List;

public class Topic {
    private String id;
    private String title;
    private String icon;
    private String verse;
    private String explanation;
    private List<String> points;

    public Topic() {}

    public Topic(String id, String title, String icon, String verse, String explanation, List<String> points) {
        this.id = id;
        this.title = title;
        this.icon = icon;
        this.verse = verse;
        this.explanation = explanation;
        this.points = points;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getVerse() { return verse; }
    public void setVerse(String verse) { this.verse = verse; }

    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }

    public List<String> getPoints() { return points; }
    public void setPoints(List<String> points) { this.points = points; }
}