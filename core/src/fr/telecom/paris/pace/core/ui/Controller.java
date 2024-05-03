package fr.telecom.paris.pace.core.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.utils.Timer;
import fr.telecom.paris.pace.core.ui.views.objects.SecretDocumentDialog;
import fr.telecom.paris.pace.core.ui.views.scenes.*;

import static com.badlogic.gdx.scenes.scene2d.actions.Actions.fadeOut;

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

    public void startGame() {
        create();
        getModel().startGame();
        GameView view = new GameView(this, getModel(), getClient());
        setScreen(view);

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
        setScreen(new MainMenu(this, getModel(), getClient()));
    }

    public void splashScreen() {
    }

    /**
     * Stop the game.
     */
    public void stopGame() {
        getModel().dispose();
    }

    /**
     * close the client.
     */
    public void closeClient() {
        Gdx.app.exit();
    }

    public void openInGameMenu() {
        setScreen(new InGameMenu(getScreen(), this, getModel(), getClient()));
    }

    public void nextYear() {
        getModel().nextYear();
        GameView gameView = (GameView) getScreen();
        View yearScreen = new YearScreen(this, getModel(), getClient());
        FadeScreen.FadeInfo fadeOut = new FadeScreen.FadeInfo(FadeScreen.FadeType.OUT, Color.BLACK, Interpolation.smoother, 2.0f);
        FadeScreen.FadeInfo fadeIn = new FadeScreen.FadeInfo(FadeScreen.FadeType.IN, Color.BLACK, Interpolation.smoother, 2.0f);

//        switchScreen(new YearScreen(this, getModel(), getClient()));

//        switchScreen(gameView);
        FadeScreen transtition = new FadeScreen(this, getModel(), getClient(), gameView,yearScreen, fadeOut);
        getClient().setScreen(transtition,false);
        Controller controller = this;
        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                gameView.setYears(getModel().getYearString());
                getClient().setScreen(new FadeScreen(controller, getModel(), getClient(), yearScreen,gameView, fadeOut), false);
            }
        }, 3);
        new SecretDocumentDialog("Secret document", this);
//
    }

    public void switchScreen(final View newScreen){
        float t = 1f;
        while(t != 0) {
            getScreen().getBackground().setColor(t,t,t,1f);
            getScreen().getStage().getBatch().setColor(t,t,t,1f);
            t -= 0.1f;
        }
        getClient().setScreen(newScreen, false);
        while(t != 1) {
            getScreen().getBackground().setColor(t,t,t,1f);
            getScreen().getStage().getBatch().setColor(t,t,t,1f);
            t += 0.1f;
        }

    }

    public void openDocument() {

    }


    public void dialogClosed() {
        nextYear();
    }
}
