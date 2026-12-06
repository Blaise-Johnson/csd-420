//Blaise Johnson
//Assignment 1.3
//December 6, 2026




package com.carddisplay;

import java.util.ArrayList;
import java.util.Collections;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class App extends Application {
    public void start (Stage stage){ // creates window 
        HBox cardRow = new HBox(10); // 10px space horizontlly between each card
        cardRow.setAlignment(Pos.CENTER);

        Button refresh = new Button("Refresh");

        displayCards(cardRow);
        refresh.setOnAction(event-> displayCards(cardRow));

        VBox root = new VBox(15, cardRow,refresh); // 15px space vertically between card row and button
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root,600,250);
        stage.setTitle("Random Cards");
        stage.setScene(scene);
        stage.show();
    }

    public void displayCards(HBox cardRow){
        ArrayList <Integer> deck = new ArrayList<>(); //holds card numbers

        for (int i = 1; //adds numbers 1 - 52
            i <= 52;
            i++){
                deck.add(i);
            }
            Collections.shuffle(deck); // randomizes deck
            cardRow.getChildren().clear(); // removes old images before adding new ones

            for (int i = 0; i < 4; i ++){
                int cardNumber = deck.get(i);
                String path = "/cards/" + cardNumber + ".png";

                Image image = new Image(
                    getClass().getResourceAsStream(path));
                ImageView view = new ImageView(image);
                view.setFitWidth(100);
                view.setPreserveRatio(true);

                cardRow.getChildren().add(view);
                
            }
    }

    public static void main (String[] args){
        launch(args);
    }
}