package net.akws.chiseled_lib.client.camera.screenflash;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ColorFlash extends Flash {
    protected int color;
    public ColorFlash(int duration, int color) {
        super(duration);
        this.color = color;
        this.duration =duration;
        this.removed = false;
    }

    @Override
    public void remove() {
        super.remove();
    }

    public void render(GuiGraphicsExtractor context, DeltaTracker tickCounter) {
        Minecraft client = Minecraft.getInstance();
        int maxX = client.getWindow().getScreenWidth();
        int maxY = client.getWindow().getScreenHeight();
        context.fill(0, 0, maxX, maxY, color);
    }
}
