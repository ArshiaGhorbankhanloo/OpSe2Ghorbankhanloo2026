package gui.guiBodenbelaege;

import business.TeppichhandelModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonArshia;

public class BodenbelaegeControl implements ObserverVonArshia {

	private BodenbelaegeView bodenbelaegeView;
	private TeppichhandelModel teppichhandelModel;

	public BodenbelaegeControl(Stage primaryStage) {
		this.teppichhandelModel = TeppichhandelModel.getInstance();
		this.teppichhandelModel.addObserver(this);
		this.bodenbelaegeView = new BodenbelaegeView(this, primaryStage, teppichhandelModel);
	}

	@Override
	public void update() {
		bodenbelaegeView.zeigeTeppicheAn();
	}
}