package org.ling.screen;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class AbstractScreen implements Screen {
    private final UUID uuid;
    private int height;
    private int width;
    private int[] buffer;

    public AbstractScreen(UUID uuid, int height, int width) {
        this.uuid = uuid;
        this.height = height;
        this.width = width;
        this.buffer = new int[height * width];
    }

    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int[] getFrameBuffer() {
        return buffer.clone();
    }

    @Override
    public void draw(Pixel pixel) {
        if (pixel.x() >= 0 && pixel.x() < width && pixel.y() >= 0 && pixel.y() < height)
            buffer[pixel.y() * this.width + pixel.x()] = pixel.argb();
    }

    @Override
    public void draw(List<Pixel> pixels) {
        for (Pixel pixel : pixels) {
            draw(pixel);
        }
    }

    @Override
    public void drawUnsafe(Pixel pixel) {
        buffer[pixel.y() * this.width + pixel.x()] = pixel.argb();
    }

    @Override
    public void drawUnsafe(List<Pixel> pixels) {
        for (Pixel pixel : pixels) {
            drawUnsafe(pixel);
        }
    }

    @Override
    public void clear(int argb) {
        Arrays.fill(buffer, argb);
    }
}
