package dev.romaingauthier.bookshop.service;


import dev.romaingauthier.bookshop.model.CoverPalette;
import dev.romaingauthier.bookshop.model.TitleLayout;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.Random;

@Service
public class BookCoverGenerator {

    private static final int WIDTH = 600;
    private static final int HEIGHT = 900;

    public byte[] generateCover(String title) {
        Random random = new Random(title.hashCode());

        Color background = CoverPalette.BACKGROUNDS[
                random.nextInt(CoverPalette.BACKGROUNDS.length)
                ];

        Color textColor = isDark(background)
                ? CoverPalette.TEXT_LIGHT
                : CoverPalette.TEXT_DARK;

        TitleLayout layout = TitleLayout.values()[
                random.nextInt(TitleLayout.values().length)
                ];

        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // background
        g.setColor(background);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // text
        g.setColor(textColor);
        g.setFont(new Font("Serif", Font.BOLD, 48));
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        drawTitle(g, title, layout);

        g.dispose();

        return toPng(image);
    }

    private void drawTitle(Graphics2D g, String title, TitleLayout layout) {
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(title);

        int x, y;

        switch (layout) {
            case TOP_LEFT -> {
                x = 40;
                y = 80;
            }
            case BOTTOM_CENTER -> {
                x = (WIDTH - textWidth) / 2;
                y = HEIGHT - 80;
            }
            default -> { // CENTER
                x = (WIDTH - textWidth) / 2;
                y = HEIGHT / 2;
            }
        }

        g.drawString(title, x, y);
    }

    private boolean isDark(Color color) {
        int brightness = (color.getRed() + color.getGreen() + color.getBlue()) / 3;
        return brightness < 128;
    }

    private byte[] toPng(BufferedImage image) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate cover", e);
        }
    }
}
