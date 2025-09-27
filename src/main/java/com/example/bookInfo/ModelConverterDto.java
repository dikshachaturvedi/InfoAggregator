package com.example.bookInfo;
import java.util.List;

    public class ModelConverterDto{
    private List<Item> items;

    // getters & setters

    public static class Item {
        private VolumeInfo volumeInfo;

        // getters & setters
    }

    public static class VolumeInfo {
        private String title;
        private List<String> authors;

        // getters & setters
    }
}
