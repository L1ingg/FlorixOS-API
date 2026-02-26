package org.ling.screen;

import java.util.List;
import java.util.UUID;

public interface Screen {
    UUID getUuid();

    int getHeight();
    int getWidth();
    int[] getFrameBuffer();

    void draw(Pixel pixel);
    void draw(List<Pixel> pixels);

    void drawUnsafe(Pixel pixel);
    void drawUnsafe(List<Pixel> pixels);

    void clear(int argb);
}
