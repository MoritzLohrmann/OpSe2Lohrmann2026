package main;

import gui.guiStadtfuehrungen.StadtfuehrungenControl;
import gui.guiStadttourismus.StadttourismusControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new StadtfuehrungenControl(primaryStage);
		Stage stadtfuehrungen = new Stage();
		new StadttourismusControl(stadtfuehrungen);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
//Version 
