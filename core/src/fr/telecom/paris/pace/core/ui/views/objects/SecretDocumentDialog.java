package fr.telecom.paris.pace.core.ui.views.objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import fr.telecom.paris.pace.core.ui.Assets;
import fr.telecom.paris.pace.core.ui.Controller;
import fr.telecom.paris.pace.core.ui.Model;
import fr.telecom.paris.pace.core.ui.PaceClient;
import fr.telecom.paris.pace.core.ui.views.scenes.View;

public class SecretDocumentDialog extends DialogWithCloseButton {

    SecretDocument document;
    ScrollPane pane;
    Camera camera;
    TextButton close;
    private Label title;
    private Label subject;
    private Label date;
    private Label content;
    private Table table;
    boolean visible = false;

    public SecretDocumentDialog(Controller controller) {
        super("Dialo",controller);
    }


    @Override
    public void init() {
        pane = initialisePanel(createTable());
        getContentTable().add(pane).expand().fill();
//        document.update(getController().getModel());
        setSize(Gdx.graphics.getWidth()/1.5f, Gdx.graphics.getHeight());
        this.setSkin(Assets.getInstance().get(Assets.AssetDir.SKIN.path() + "ui.json", Skin.class));
    }

    @Override
    public float getPrefHeight() {
        return Math.max(Gdx.graphics.getHeight() / 1.5f, 300);
    }

    public float getPrefWidth() {
        return Math.max(Gdx.graphics.getWidth() / 2, 500);
    }


    public void initInput() {
    }

    private Table createTable() {
        Skin skin = Assets.getInstance().getSkin();

        title = new Label("Top Secret Document", skin);
        subject = new Label("Subject: ", skin);
        date = new Label("Date: ", skin);
        content = new Label("Content: ", skin);
        content.setWrap(true);
        content.setText("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Praesent pulvinar pretium nisi, vitae laoreet elit lacinia ac. Maecenas mollis congue sem et dapibus. Nulla fringilla sollicitudin urna, a porttitor risus ultricies a. Proin commodo at dui sed congue. Aliquam facilisis dui in consequat luctus. Mauris sit amet sapien ut purus porta venenatis vitae vitae orci. Donec viverra, ex ut pulvinar ornare, purus quam rutrum lorem, sit amet lobortis tellus nisl sit amet risus. Integer ac justo ac quam venenatis gravida sit amet id justo.\n" +
                "\n" +
                "Morbi tincidunt purus at elit ornare, non lacinia odio accumsan. In a odio sapien. Maecenas at ex finibus, sodales lacus et, commodo neque. Praesent euismod ante sit amet nibh auctor vehicula. Praesent dui ex, consequat vel est id, consequat congue ante. Sed ante lectus, imperdiet vel vehicula non, tristique sed nisi. Ut convallis porta convallis. Suspendisse sit amet pretium enim. Etiam tempus felis feugiat neque vulputate dapibus.\n" +
                "\n" +
                "Aliquam quis nunc sit amet nisl finibus ultricies. Orci varius natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. Etiam sagittis, magna eu sagittis accumsan, orci ipsum gravida erat, id volutpat nibh odio placerat justo. Praesent blandit ultrices quam vel euismod. Quisque sit amet pretium magna, eu vestibulum diam. In faucibus posuere arcu, ac faucibus nisi volutpat non. Nullam commodo porttitor turpis, sed convallis tortor tincidunt non.\n" +
                "\n" +
                "Proin sollicitudin et est ac commodo. Sed in dui eget turpis gravida bibendum. Maecenas gravida suscipit mauris nec volutpat. Etiam a sem quis tellus pretium ultrices. Nunc eget pretium ligula. Donec orci leo, malesuada vel nisl eget, posuere eleifend mi. Donec tempor, lacus ut blandit efficitur, erat nibh maximus velit, sit amet gravida justo erat eget nibh. Vestibulum id elementum est. Etiam magna ligula, vestibulum nec mattis quis, blandit sit amet tellus. Cras quis lorem imperdiet, fringilla mauris in, imperdiet arcu. Aenean volutpat velit lorem, vitae dignissim ex posuere sit amet. Mauris egestas auctor mi a tincidunt. Phasellus quis mattis purus. In tincidunt odio nec risus varius, at semper mauris porttitor. Pellentesque laoreet sed lectus quis tincidunt. In eu diam quam.\n" +
                "\n" +
                "Sed congue leo magna. Praesent interdum semper lacus sed sodales. Fusce porta ante et pellentesque elementum. Nulla elementum eros sit amet nisl pellentesque, vel dapibus nibh aliquam. Vivamus risus neque, iaculis id ligula et, mattis pretium mi. Nulla ut eros lobortis, mattis urna vel, tristique urna. Duis iaculis enim ac dui vestibulum interdum. Phasellus in ultricies purus, nec luctus mauris. Morbi vel dolor ligula. Integer quis turpis eget urna venenatis eleifend. Quisque sit amet venenatis odio. Donec convallis tincidunt faucibus. Sed at interdum tellus, in mattis lacus. Donec auctor dictum augue id porta.");

        // Underline the subject
        subject.getStyle().font.getData().markupEnabled = true;
        date.setColor(0,0,0,1);
        content.setColor(0,0,0,1);
        title.setColor(0,0,0,1);
        subject.setColor(0,0,0,1);

        table = new Table();

        // Add the title, subject, date, and content to the table
        table.add(title).expandX().pad(10);
        table.row();
        table.add(subject).expandX().pad(10).left();
        table.row();
        table.add(date).expandX().pad(10).left();
        table.row();
        table.add(content).expand().fill().pad(10);
        return table;
    }

    public void update() {
//        document.update(getController().getModel());
    }

    private ScrollPane initialisePanel(Table table) {
        ScrollPane pane = new ScrollPane(table, Assets.getInstance().getSkin());
        pane.setScrollbarsVisible(false);
        pane.setScrollingDisabled(true, false);
        pane.setScrollbarsVisible(true);
        pane.setCancelTouchFocus(false);
        pane.setSmoothScrolling(true);
        return pane;
    }

    public void resize(int width, int height) {
//        document.resize(width, height);
        float scaleX = 2f;
        float scaleY = 1.5f;
        setSize(width/scaleX, height/scaleY);
        setPosition(width/(2*scaleX), height/5f);
        title.setFontScale(table.getScaleX() / 1.5f,table.getScaleY()/ 1.5f);
        subject.setFontScale(table.getScaleX()/ 1.5f,table.getScaleY()/ 1.5f);
        date.setFontScale(table.getScaleX()/ 1.5f,table.getScaleY()/ 1.5f);
        content.setFontScale(table.getScaleX()/ 1.5f,table.getScaleY()/ 1.5f);


    }
}
