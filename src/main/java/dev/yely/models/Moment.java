package dev.yely.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Moment {
    private String id;
    private String title;
    private LocalDate date;
    private String description;
    private Emotion emotion;
    private LocalDateTime recordDate;
    private LocalDateTime updateDate;

    public Moment(String title, LocalDate date, String description, Emotion emotion) {
        this.title = title;
        this.date = date;
        this.description = description;
        this.emotion = emotion;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }

    public LocalDateTime getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(LocalDateTime recordDate) {
        this.recordDate = recordDate;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setEmotion(Emotion emotion) {
        this.emotion = emotion;
    }
}
