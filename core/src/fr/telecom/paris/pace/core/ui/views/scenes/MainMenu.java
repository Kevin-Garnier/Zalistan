package fr.telecom.paris.pace.core.ui.views.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;
import fr.telecom.paris.pace.core.ui.PaceClient;

public class MainMenu extends View {

    private Button startButton;

    private Button settingsButton;

    private Button exitButton;

    public MainMenu(Controller controller, Model model, PaceClient pace) {
        super(controller, model, pace);
    }

    @Override
    public void init() {
        Viewport viewport = new ScreenViewport();
        Skin skin = getAssets().getSkin();
        startButton = new TextButton(getAssets().getText("start"), skin);
        settingsButton = new TextButton(getAssets().getText("settings"), skin);
        exitButton = new TextButton(getAssets().getText("exit"), skin);
        initListener();
        setStage(viewport);
        addActor(drawTable());
        Gdx.input.setInputProcessor(getStage());

    }

    @Override
    public void draw(float delta) {
        getStage().draw();
    }

    private Table drawTable() {
        Table table = new Table();
        table.setFillParent(true);
        //table.top();
        table.add().expand();
        table.row();
        table.add().expand();
        table.row();
        table.add(startButton).expand();
        table.row();
        table.add(settingsButton).expand();
        table.row();
        table.add(exitButton).expand();

        return table;
    }

    private void initListener() {
        startButton.addListener(
                new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
//                        getController().playSound(buttonSound);
                    }
                }
        );


        settingsButton.addListener(
                new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
//                        getController().playSound(buttonSound);
                    }
                }
        );
        exitButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
//                getController().playSound(buttonSound);
//                getController().closeClient();
            }
        });

    }


}
