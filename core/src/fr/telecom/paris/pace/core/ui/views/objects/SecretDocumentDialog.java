package fr.telecom.paris.pace.core.ui.views.objects;

import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;

public class SecretDocumentDialog extends DialogWithCloseButton{

    SecretDocument document;
    ScrollPane pane;
    /**
     * Creates a dialog with an exit button
     *
     * @param title      the name of the dialog
     * @param controller
     */
    public SecretDocumentDialog(String title, Controller controller) {
        super(title, controller);
    }

    @Override
    public void init() {
        document = new SecretDocument();
        pane = initialisePanel(document);
        getContentTable().add(pane).expand().fill();

    }

    @Override
    public void initInput() {

    }



    public void update() {
        document.update(getController().getModel());
    }

    private ScrollPane initialisePanel(Table table) {
        ScrollPane pane = new ScrollPane(table);
        pane.setScrollbarsVisible(false);
        pane.setScrollingDisabled(true, false);
        pane.setScrollbarsVisible(true);
        pane.setCancelTouchFocus(false);
        pane.setSmoothScrolling(true);
        return pane;
    }

    private void resize() {
        float x = this.getX();
        float y = this.getY();
        float h = this.getHeight();
        this.setPosition(x, y - (this.getPrefHeight() - h));
        pane.setSize(1000, 1000);
        pane.getActor().getParent().setSize(200, 100);
        document.resize();

    }


}
