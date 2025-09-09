package org.jepoy;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import org.jepoy.states.GameStateMachine;
import org.jepoy.states.StartGameState;

public class Main extends ApplicationAdapter {

    private GameContext ctx;

    @Override
    public void create() {
        OrthographicCamera camera = new OrthographicCamera(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        FitViewport viewport = new FitViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), camera);
        camera.setToOrtho(false);
        ShapeRenderer shapeRenderer = new ShapeRenderer();
        shapeRenderer.setAutoShapeType(true);
        SpriteBatch spriteBatch = new SpriteBatch();
        GameStateMachine gameStateMachine = new GameStateMachine();

        ctx = new GameContext(gameStateMachine, camera, viewport, spriteBatch, shapeRenderer);
        gameStateMachine.push(new StartGameState(ctx));
    }

    @Override
    public void render () {
        ctx.getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);

        ctx.getCamera().update();
        ctx.getGsm().update(Gdx.graphics.getDeltaTime());

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        ctx.getBatch().setProjectionMatrix(ctx.getCamera().combined);
        ctx.getBatch().begin();
        ctx.getGsm().render();
        ctx.getBatch().end();

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        ctx.getShapes().begin();
        ctx.getGsm().shapeRender();
        ctx.getShapes().end();
    }

    @Override
    public void dispose() {
        ctx.getBatch().dispose();
        ctx.getShapes().dispose();
    }
}
