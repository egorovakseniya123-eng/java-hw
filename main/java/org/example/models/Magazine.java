package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Magazine extends Edition {
    private int issueNumber;
    private final List<String> advertisers = new ArrayList<>();

    public Magazine(String title) {
        super(title);
    }

    public void setIssueNumber(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Номер выпуска должен быть > 0");
        }
        this.issueNumber = number;
    }

    public void addAdvertisement(String advertiser) {
        if (advertiser == null || advertiser.isBlank()) {
            throw new IllegalArgumentException("Не указан рекламодатель");
        }
        advertisers.add(advertiser);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public List<String> getAdvertisers() {
        return advertisers;
    }
}
