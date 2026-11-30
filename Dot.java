import java.awt.*;

public class Dot {
    private Point center;
    private int radius;
    private Color color;

    public Dot(Point center) {
        this.center = center;
        radius = 25;
        color = new Color(0,255,255);
    }

    public void paintComponent(Graphics g){
        Color old = g.getColor();
        g.setColor(color);
        int topX = center.x - radius;
        int topY = center. y- radius;
        g.fillOval(topX,topY,radius*2,radius*2);
    }

    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
