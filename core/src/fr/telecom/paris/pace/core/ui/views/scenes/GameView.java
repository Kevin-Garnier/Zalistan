package fr.telecom.paris.pace.core.ui.views.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import fr.telecom.paris.pace.core.ui.Assets;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;
import fr.telecom.paris.pace.core.ui.PaceClient;
import fr.telecom.paris.pace.core.ui.views.objects.SecretDocument;
import fr.telecom.paris.pace.core.ui.views.objects.SecretDocumentDialog;

public class GameView extends View{
    private TextButton menuButton;

    private Label years;

    private Table table;

    private Camera camera;

    private SecretDocumentDialog documentDialog;

    public GameView(Controller controller, Model model, PaceClient pace) {
        super(controller, model, pace);
    }



    @Override
    public void init() {
        initGameViewUI();
        initInput();
        setBackground(new Texture(Gdx.files.internal("background/dictator_office.jpeg")));
    }

    private void initInput() {
        menuButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                getController().playSound(Assets.getInstance().getSound());
                getController().nextYear();
            }
        });
    }

    private void initGameViewUI() {
        // Create the game view UI
        camera = new OrthographicCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        menuButton = new TextButton(getAssets().getText("menu"), getAssets().getSkin());
        years = new Label(getModel().getYearString(), getAssets().getSkin());


        Viewport viewport = new ScreenViewport(camera);
        setStage(viewport);
        setStage(viewport);
        table = new Table();
        table.setFillParent(true);
        table.top().left();


        // Attach menuButton to the top left of the screen
        table.add(menuButton).top().left().expandX().pad(10);

        // Attach years label to the top right of the screen
        table.add(years).top().right().expandX().pad(10);

        // Move to the next row and expand it to push the buttons to the top
        table.row().expand().fill();
        table.row().expand().fill();


        addActor(table);

        addActor(table);
        addInput(getStage());

        documentDialog = new SecretDocumentDialog(getController());
        documentDialog.show(getStage());

    }

    @Override
    public void draw(float delta) {
        getBatch().setTransformMatrix(camera.view);
        getBatch().setProjectionMatrix(camera.projection);
        getBatch().begin();
        getBackground().draw(getBatch());
        getBatch().end();
        getStage().act(delta);
        getStage().draw();
//        documentDialog.draw(delta);

    }

    public void setYears(String years) {
        this.years.setText(years);
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        table.setSize(width / 4.0f, height / 4.0f);
        for(Cell cell : table.getCells()) {
            if (cell.getActor().getClass() == TextButton.class)
                ((TextButton) cell.getActor()).getLabel().setFontScale(table.getScaleX(), table.getScaleY());
        }
        years.setFontScale(table.getScaleX(), table.getScaleY());
        camera.update();
        getBackground().setSize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        documentDialog.resize(width, height);
    }

    public void showDocument() {
        documentDialog = new SecretDocumentDialog(getController());
        documentDialog.show(getStage());
    }
}
