package gui.guiTeppichhandel;

import java.io.IOException;
import business.Teppich;
import business.TeppichhandelModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonArshia;

public class TeppichhandelControl implements ObserverVonArshia {

	private TeppichhandelView teppichhandelView;
	private TeppichhandelModel teppichhandelModel;

	public TeppichhandelControl(Stage primaryStage) {
		this.teppichhandelModel = TeppichhandelModel.getInstance();
		this.teppichhandelModel.addObserver(this);
		// Passend zu deinem Konstruktor: (TeppichhandelControl, Stage)
		this.teppichhandelView = new TeppichhandelView(this, primaryStage);
	}

	public void nehmeTeppichAuf() {
		try {
			this.teppichhandelModel.addTeppich(new Teppich(
				teppichhandelView.getTxtArtikelnummer(),
				teppichhandelView.getTxtKategorie(),
				Integer.parseInt(teppichhandelView.getTxtBreite()),
				Integer.parseInt(teppichhandelView.getTxtLaenge()),
				teppichhandelView.getTxtFarben().split(";")
			));
		} catch (Exception exc) {
			teppichhandelView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void zeigeTeppicheAn() {
		if (this.teppichhandelModel.getTeppich().size()>0) {
			StringBuffer text=new StringBuffer();
			for(Teppich t:teppichhandelModel.getTeppich()) {
				text.append(t.gibTeppichZurueck(' ')+"\n");
			}
			teppichhandelView.setTxtAnzeige(text.toString());
		} else {
			this.teppichhandelView.zeigeInformationsfensterAn(
				"Bisher wurde kein Teppich aufgenommen!"
			);
		}
	}

	public void leseAusDatei(String typ) {
		try {
			if ("csv".equals(typ) || "txt".equals(typ)) {
				this.teppichhandelModel.leseAusDatei(typ);
			} else {
				teppichhandelView.zeigeInformationsfensterAn("Noch nicht implementiert!");
			}
		} catch (IOException exc) {
			teppichhandelView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			teppichhandelView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeTeppicheInDatei(String typ) {
		try {
			if ("csv".equals(typ)) {
				this.teppichhandelModel.schreibeTeppicheInCsvDatei();
				teppichhandelView.zeigeInformationsfensterAn("Die Teppiche wurden gespeichert!");
			} else {
				teppichhandelView.zeigeInformationsfensterAn("Noch nicht implementiert!");
			}
		} catch (IOException exc) {
			teppichhandelView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			teppichhandelView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void update() {
		zeigeTeppicheAn();
	}
}