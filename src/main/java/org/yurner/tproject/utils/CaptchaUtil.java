package org.yurner.tproject.utils;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 验证码生成工具类
 */
public class CaptchaUtil {

    private static final String CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789";
    private static final String[] FONT_NAMES = {"Arial", "Helvetica", "Times New Roman", "Georgia", "Courier New"};
    private static final int CODE_LENGTH = 4;
    private static final int WIDTH = 120;
    private static final int HEIGHT = 40;
    private static final int FONT_SIZE = 28;

    /**
     * 生成验证码图片并返回验证码字符串
     */
    public static String generateCode() {
        StringBuilder code = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(CODE_CHARS.charAt(random.nextInt(CODE_CHARS.length())));
        }
        return code.toString();
    }

    /**
     * 生成验证码图片
     */
    public static void generateImage(String code, OutputStream out) throws IOException {
        // 创建图片缓冲区
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 设置背景色
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // 绘制边框
        g.setColor(new Color(229, 231, 235));
        g.drawRect(0, 0, WIDTH - 1, HEIGHT - 1);

        // 绘制干扰线和噪点
        drawInterference(g);

        // 绘制验证码
        drawCode(g, code);

        // 输出图片
        ImageIO.write(image, "PNG", out);
    }

    /**
     * 绘制干扰线和噪点
     */
    private static void drawInterference(Graphics2D g) {
        Random random = new Random();

        // 绘制干扰线
        g.setStroke(new BasicStroke(1.5f));
        for (int i = 0; i < 3; i++) {
            g.setColor(new Color(random.nextInt(200), random.nextInt(200), random.nextInt(200), 100));
            int x1 = random.nextInt(WIDTH);
            int y1 = random.nextInt(HEIGHT);
            int x2 = random.nextInt(WIDTH);
            int y2 = random.nextInt(HEIGHT);
            g.drawLine(x1, y1, x2, y2);
        }

        // 绘制噪点
        for (int i = 0; i < 50; i++) {
            g.setColor(new Color(random.nextInt(200), random.nextInt(200), random.nextInt(200)));
            int x = random.nextInt(WIDTH);
            int y = random.nextInt(HEIGHT);
            g.fillRect(x, y, 2, 2);
        }
    }

    /**
     * 绘制验证码文字
     */
    private static void drawCode(Graphics2D g, String code) {
        Random random = new Random();
        int charWidth = WIDTH / CODE_LENGTH;

        for (int i = 0; i < code.length(); i++) {
            String charStr = String.valueOf(code.charAt(i));

            // 随机颜色
            int red = random.nextInt(80) + 20;
            int green = random.nextInt(80) + 20;
            int blue = random.nextInt(80) + 20;
            g.setColor(new Color(red, green, blue));

            // 随机字体
            g.setFont(new Font(FONT_NAMES[random.nextInt(FONT_NAMES.length)], Font.BOLD, FONT_SIZE));

            // 随机旋转角度
            double angle = (random.nextDouble() - 0.5) * 0.4;
            g.rotate(angle, i * charWidth + charWidth / 2, HEIGHT / 2);

            // 绘制字符
            int x = i * charWidth + 10;
            int y = HEIGHT / 2 + FONT_SIZE / 3;
            g.drawString(charStr, x, y);

            // 恢复旋转
            g.rotate(-angle, i * charWidth + charWidth / 2, HEIGHT / 2);
        }
    }

    /**
     * 验证验证码是否正确（忽略大小写）
     */
    public static boolean verify(String inputCode, String sessionCode) {
        if (inputCode == null || sessionCode == null) {
            return false;
        }
        return inputCode.equalsIgnoreCase(sessionCode);
    }
}
