package com.example.eventmanagement;

public class DataClass {
    private String dataTitle;
    private String dataDesc;
    private String dataCategory;
    private int dataImage;

    public DataClass(String dataTitle, String dataDesc, String dataCategory, int dataImage) {
        this.dataTitle = dataTitle;
        this.dataDesc = dataDesc;
        this.dataCategory = dataCategory;
        this.dataImage = dataImage;
    }

    public String getDataTitle() {
        return dataTitle;
    }

    public String getDataDesc() {
        return dataDesc;
    }

    public String getDataCategory() {
        return dataCategory;
    }

    public int getDataImage() {
        return dataImage;
    }
}
