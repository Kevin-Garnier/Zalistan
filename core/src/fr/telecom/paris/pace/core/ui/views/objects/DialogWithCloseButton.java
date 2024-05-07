package fr.telecom.paris.pace.core.ui.views.objects;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import fr.telecom.paris.pace.core.ui.Assets;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;

public abstract class DialogWithCloseButton extends Dialog {
    private final CheckBox exitBox;

    private final Controller controller;

    /**
     * Creates a dialog with an exit button
     *
     * @param title the name of the dialog
     */
    public DialogWithCloseButton(String title, Controller controller) {
        super("", Assets.getInstance().get(Assets.AssetDir.SKIN.path() + "ui.json", Skin.class));
        this.controller = controller;
        exitBox = new CheckBox("", Assets.getInstance().get(Assets.AssetDir.SKIN.path() + "ui.json", Skin.class));
        setClip(false);
        setTransform(true);
        getTitleTable().add(exitBox).padRight(10).padTop(-exitBox.getHeight());
        exitBox.setChecked(true);
        exitBox.addListener(
                new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
                        controller.playSound(Assets.getInstance().getSound());
                        controller.dialogClosed();
                        hide();
                        exitBox.setChecked(true);
                    }
                });
        this.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (x < 0 || y < 0 || x > getWidth() || y > getHeight()) {
                    controller.dialogClosed();
                    hide();
                    return true;
                }
                return false;
            }
        });
        init();
        initInput();
        update();

    }

    public abstract void init();

    public abstract void initInput();

    public abstract void update();

    /***************** setters and getters *****************/

    public CheckBox getCloseButtonMenu() {
        return exitBox;
    }

    public Controller getController() {
        return controller;
    }

}
