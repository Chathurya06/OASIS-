package com.reservation;

import java.util.ArrayList;
import java.util.List;

public class TrainManager {
    private List<String> trains = new ArrayList<>();

    public void addTrain(String trainName, String trainNumber) {
        String trainInfo = trainNumber + " - " + trainName;
        trains.add(trainInfo);
        System.out.println("Train added successfully: " + trainInfo);
    }

    public void viewTrains() {
        if (trains.isEmpty()) {
            System.out.println("No trains available.");
            return;
        }
        System.out.println("===== List of Trains =====");
        for (String train : trains) {
            System.out.println(train);
        }
    }
}
