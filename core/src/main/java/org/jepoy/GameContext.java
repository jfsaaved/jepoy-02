package org.jepoy;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import org.jepoy.states.GameStateMachine;

public class GameContext {
    private final GameStateMachine gsm;
    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final SpriteBatch batch;
    private final ShapeRenderer shapes;

    public GameContext(GameStateMachine gsm,
                       OrthographicCamera camera,
                       FitViewport viewport,
                       SpriteBatch batch,
                       ShapeRenderer shapes) {
        this.gsm = gsm;
        this.camera = camera;
        this.viewport = viewport;
        this.batch = batch;
        this.shapes = shapes;
    }

    public GameStateMachine getGsm() {
        return gsm;
    }

    public OrthographicCamera getCamera() {
        return camera;
    }

    public FitViewport getViewport() {
        return viewport;
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public ShapeRenderer getShapes() {
        return shapes;
    }

}
