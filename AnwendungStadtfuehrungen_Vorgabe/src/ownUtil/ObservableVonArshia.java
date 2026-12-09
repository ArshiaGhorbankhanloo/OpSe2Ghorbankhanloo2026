package ownUtil;

public interface ObservableVonArshia {
	public void addObserver(ObserverVonArshia obs);
	public void removeObserver(ObserverVonArshia obs);
	public void notifyObservers();
}