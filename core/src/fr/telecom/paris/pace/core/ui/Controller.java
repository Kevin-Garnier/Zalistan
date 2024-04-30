package fr.telecom.paris.pace.core.ui;

import com.badlogic.gdx.audio.Sound;
import fr.telecom.paris.pace.core.ui.views.scenes.View;

public class Controller {

    private Model model;
    private PaceClient pace;

    /**
     * The screen to control.
     */
    private View screen;

    public Controller(Model model, PaceClient paceClient, View screen) {
        this.model = model;
        this.pace = paceClient;
    }

    public Controller(Model model, PaceClient paceClient) {
        this(model, paceClient, null);
    }

    public void create() {
        model = new Model();
    }

    public void stratGame() {

    }

    public void openSettings() {
        Model model = getModel();
        getClient().getAssets().load();
//        setScreen(new Settings(getScreen(), this, model, getClient()));
    }

    public void back(View previous) {
        setScreen(previous);
    }

    public Model getModel() {
        return model;
    }

    public void playSound(Sound sound) {
        if (sound != null) {
            sound.play(getClient().getSoundVolume());
        }
    }

    public PaceClient getClient() {
        return pace;
    }

    public View getScreen() {
        return screen;
    }

    public void setScreen(View screen) {
        this.screen = screen;
        getClient().setScreen(screen);
    }

    public void openMainMenu() {
    }

    public void splashScreen() {
    }

    /**
     * Stop the game.
     */
    public void stopGame() {
        getModel().dispose();
    }
}
