package com.library.bookapp.data;

import com.google.gson.annotations.SerializedName;

public class UpdateBookRequest {

    private int id;

    private String title;

    private String description;

    private String author;

    private String publisher;

    @SerializedName("publication_year")
    private int publicationYear;

    @SerializedName("edition_number")
    private int editionNumber;

    private String thumbnail;

    private int pages;

    private String category;

    private String format;

    public UpdateBookRequest(int id, String title, String description, String author, String publisher, int publicationYear, int editionNumber, String thumbnail, int pages, String category, String format) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.author = author;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.editionNumber = editionNumber;
        this.thumbnail = thumbnail;
        this.pages = pages;
        this.category = category;
        this.format = format;
    }

    public UpdateBookRequest() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public int getEditionNumber() {
        return editionNumber;
    }

    public void setEditionNumber(int editionNumber) {
        this.editionNumber = editionNumber;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}
