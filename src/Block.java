import java.awt.*;
import javax.swing.*;

public class Block {

    private int x, y;
    private int w, h;

    private boolean swinging = true;   // แกว่งซ้าย-ขวา
    private boolean falling = false;   // ❗ เริ่มต้นต้อง false

    private int speed = 4;
    private int dir = 1;

    private int fallSpeed = 10;

    private Image img;

    public Block(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        img = new ImageIcon(getClass().getResource("/resources/room.png")).getImage();
    }

    // ================= UPDATE =================
    public void update() {

        // 🪝 แกว่ง
        if (swinging) {
            x += speed * dir;

            if (x < 0 || x > 400 - w) {
                dir *= -1;
            }
        }

        // ⬇️ ตก
        if (falling) {
            y += fallSpeed;
        }
    }

    // ================= DRAW =================
    public void draw(Graphics g, int camY) {

        // วาด block
        g.drawImage(img, x, y - camY, w, h, null);

        // วาดเชือก (เฉพาะตอนแกว่ง)
        if (swinging) {
            g.setColor(Color.BLACK);
            g.drawLine(x + w / 2, y - camY - 50, x + w / 2, y - camY);
        }
    }

    // ================= CONTROL =================

    // กด space → ปล่อย block
    public void drop() {
        swinging = false;
        falling = true;
    }

    // หยุดตก (ตอนชนตึก)
    public void stopFalling() {
        falling = false;
    }

    // ใช้กับ Building (แรงเอียง)
    public void applyForce(double f) {
        x += (int) f;
    }

    public boolean isFalling() {
        return falling;
    }

    // ================= GETTERS =================
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return w; }
    public int getHeight() { return h; }

    public void setY(int y) {
        this.y = y;
    }
}