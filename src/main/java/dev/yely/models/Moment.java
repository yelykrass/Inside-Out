package dev.yely.models;

public class Moment {
    private String title;
    private String momentDate;
    private String description;
    private Long propertyId;

    public Moment(String title, String momentDate, String description, Long propertyId) {
        this.title = title;
        this.momentDate = momentDate;
        this.description = description;
        this.propertyId = propertyId;
    }

    // Getter
    public String getTitle() {
        return title;
    }

    public String getMomentDate() {
        return momentDate;
    }

    public String getDescription() {
        return description;
    }

    public Long propertyId() {
        return propertyId;
    }
    // Setter

    public void setTitle(String title) {
        this.title = title;
    }

    public void setMomentDate(String momentDate) {
        this.momentDate = momentDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }
}
