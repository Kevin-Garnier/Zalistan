package fr.telecom.paris.pace.core.ui.views.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import fr.telecom.paris.pace.core.ui.Assets;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;
import fr.telecom.paris.pace.core.ui.PaceClient;

public class Settings extends ViewWithPrevious {

    private Sound buttonSound;
    private final Label musicVolumeLabel;
    private final Label soundVolumeLabel;

    private final Button back;

    private final Slider musicVolume;

    private final Slider soundVolume;

    private final Label fullScreenLabel;

    private final CheckBox fullScreen;

    private final ScrollPane pane;
    public Settings(View previous, Controller controller, Model model, PaceClient pace) {
        super(previous, controller, model, pace);
        Skin skin = getAssets().getSkin();
        buttonSound = Assets.getInstance().getSound();
        musicVolumeLabel = new Label(Assets.getInstance().getText("music_volume"), skin);
        soundVolumeLabel = new Label(Assets.getInstance().getText("sound_volume"), skin);
        back = new TextButton(Assets.getInstance().getText("back"), skin);
        musicVolume = new Slider(0, 100, 10, false, skin);
        soundVolume = new Slider(0, 100, 10, false, skin);
        fullScreenLabel = new Label(Assets.getInstance().getText("fullscreen"), skin);
        fullScreen = new CheckBox("", skin);
        pane = new ScrollPane(null, skin);

    }

    @Override
    public void init() {
        Viewport viewport = new ScreenViewport();
        viewport.apply();
        initListener();
        setStage(viewport);
        pane.setActor(drawTable());
        pane.setColor(Color.BLACK);
        pane.setScrollingDisabled(true, false);
        pane.setScrollbarsVisible(true);
        pane.setCancelTouchFocus(false);
        pane.setSmoothScrolling(true);
        Table table = new Table();
        table.setFillParent(true);
        table.add(pane).expand().fill();
        addActor(table);
        Gdx.input.setInputProcessor(getStage());
    }

    @Override
    public void draw(float delta) {

    }

    private Table drawTable() {
        Table table = new Table();
        float padR = 30f;
        float padL = 10f;
        float padC = 10;
        Label empty = new Label(
                "", Assets.getInstance().getSkin()
        );

        table.setFillParent(true);
        table.add(fullScreenLabel).padRight(padR).left();
        table.add(fullScreen).center().pad(padC);
        table.row();
        table.add(musicVolumeLabel).padRight(padR).left();
        table.add(musicVolume).center().pad(padC);
        table.row();
        table.add(soundVolumeLabel).padRight(padR).left();
        table.add(soundVolume).center().pad(padC);
        table.row();
        table.add(back);
        table.row();
        table.add(empty);
        table.row();
        table.add(empty);

        return table;
    }

    /**
     * Init the buttons' listener.
     */
    private void initListener() {
        back.addListener(
                new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
                        getController().playSound(buttonSound);
                        getController().back(getPrevious());
                        pane.cancel();
                    }
                }
        );

        musicVolume.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                getController().playSound(buttonSound);
                getClient().setMusicVolume(musicVolume.getValue() / 100);
                pane.cancel();
            }
        });
        soundVolume.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                getController().playSound(buttonSound);
                getClient().setSoundVolume(soundVolume.getValue() / 100);
                pane.cancel();
            }
        });

        fullScreen.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                getController().playSound(buttonSound);
                getClient().setFullScreen(fullScreen.isChecked());
                pane.cancel();
            }
        });
    }
}
