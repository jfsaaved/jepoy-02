package org.jepoy.states;

import org.jepoy.GameContext;
import org.jepoy.shapes.rectangles.TopDialogueBox;
import org.jepoy.text.dungeon.DungeonTypeWriterText;

public class StartGameState extends State {

    DungeonTypeWriterText typewriterTextDungeon;

    public StartGameState(GameContext ctx) {
        super(ctx);
        typewriterTextDungeon = new DungeonTypeWriterText(new TopDialogueBox(), 8f, 2f);
        typewriterTextDungeon.setText("Hello World! I am done with that shit, I will never do that shit ever again.");
    }

    @Override
    void update(float dt) {
        typewriterTextDungeon.update(dt);
    }

    @Override
    void handleInput() {
    }

    @Override
    void render() {
        typewriterTextDungeon.draw(ctx.getBatch(), ctx.getViewport());
    }

    @Override
    void shapeRender() {
        ctx.getShapes().rect(typewriterTextDungeon.getBox().getX(), typewriterTextDungeon.getBox().getY(), typewriterTextDungeon.getBox().getWidth(), typewriterTextDungeon.getBox().getHeight());
    }

    @Override
    void dispose() {
    }

}
