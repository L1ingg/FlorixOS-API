package org.ling.screen;

import java.util.Arrays;
import java.util.List;

public class FlorixScreen implements Screen {
    private int height;
    private int width;
    private int[] buffer;

    public FlorixScreen(int height, int width) {
        this.height = height;
        this.width = width;
        this.buffer = new int[height * width];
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
