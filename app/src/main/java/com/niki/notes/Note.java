package com.niki.notes;

public class Note implements Comparable<Note>{
    @Override
    public int compareTo(Note o) {
        if(this.getPrioritet() < o.getPrioritet()){
            return -1;
        } else if (this.getPrioritet() > o.getPrioritet()) {
            return 1;
        }
        return 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private int id;
    private String title;
    private String dayOfWeek;
    private int prioritet;
    private String description;

    public Note(int id , String title, int prioritet, String dayOfWeek, String description) {
        this.id = id;
        this.title = title;
        this.prioritet = prioritet;
        this.dayOfWeek = dayOfWeek;
        this.description = description;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }



    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPrioritet() {
        return prioritet;
    }

    public void setPrioritet(int prioritet) {
        this.prioritet = prioritet;
    }
}
