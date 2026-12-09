package main;

import gui.guiBodenbelaege.BodenbelaegeControl;
import gui.guiTeppichhandel.TeppichhandelControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

	@Override
	public void start(Stage primaryStage) {
		new TeppichhandelControl(primaryStage);

		Stage fensterBodenbelaege = new Stage();
		new BodenbelaegeControl(fensterBodenbelaege);
	}

	public static void main(String[] args) {
		launch(args);
	}
}