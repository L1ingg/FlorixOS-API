package org.ling.screen;

import java.util.List;

public interface Screen {
    int getHeight();
    int getWidth();
    int[] getFrameBuffer();

    void draw(Pixel pixel);
    void draw(List<Pixel> pixels);

    void drawUnsafe(Pixel pixel);
    void drawUnsafe(List<Pixel> pixels);

    void clear(int argb);
}
