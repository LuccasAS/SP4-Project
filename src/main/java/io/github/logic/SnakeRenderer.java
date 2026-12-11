package io.github.logic;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

import java.util.ArrayList;
import java.util.List;
public class SnakeRenderer {

    private final int cell;

    private final String headFile = "snake.png"; //Kan laves om
    public static final String itemFile = "book.png"; //Kan laves om
    private final Image head  = load(headFile);
    private final Image Item = load(itemFile);

    // Farve og tykkelse aflæses fra kropsbilledet, så linjen ligner sprites
    private final Color bodyColor = load(headFile).getPixelReader().getColor(20, 20); //256, 70 - 370, 416
    private final double bodyWidth;

    public SnakeRenderer(int cellSize) { //Regner tykkelse på kroppen
        this.cell = cellSize;
        this.bodyWidth = cellSize * 0.75;   //Kroppen i sprites er 30 af 40 px bred
    }

    // Henter et billede fra mappen resources/images
    private Image load(String name) {
        return new Image(getClass().getResourceAsStream("/images/" + name));
    }

    public void drawFruit(GraphicsContext gc, Cell c) {
        gc.drawImage(Item, c.getX() * cell, c.getY() * cell, cell, cell);
    }

    public void drawSnake(GraphicsContext gc, Snake snake, double progress) {
        List<Cell> segs = new ArrayList<>(snake.getBody()); //Index 0 = hoved
        int n = segs.size();

        //Hovedets position: glider fra forrige hovedfelt til det nuværende
        Cell headCell = segs.get(0);
        Cell headFrom = snake.getPreviousHead() != null ? snake.getPreviousHead() : headCell;
        double headX = lerp(centerX(headFrom), centerX(headCell), progress);
        double headY = lerp(centerY(headFrom), centerY(headCell), progress);

        //Kroppen: en linje fra hovedet gennem alle felter og ud til halen
        if (n > 1) {
            List<double[]> points = new ArrayList<>();
            addPoint(points, headX, headY);
            for (int i = 1; i < n; i++) {
                addPoint(points, centerX(segs.get(i)), centerY(segs.get(i)));
            }

            //Halen glider fra feltet den forlod hen mod sit nuværende felt
            Cell tailCell = segs.get(n - 1);
            Cell tailFrom = snake.getPreviousTail();
            if (tailFrom != null) {
                double tx = lerp(centerX(tailFrom), centerX(tailCell), progress);
                double ty = lerp(centerY(tailFrom), centerY(tailCell), progress);
                addPoint(points, tx, ty);
            }

            gc.save();
            gc.setStroke(bodyColor);
            gc.setLineWidth(bodyWidth);
            gc.setLineCap(StrokeLineCap.ROUND);     //Rund hale
            gc.setLineJoin(StrokeLineJoin.ROUND);   //Runde sving
            gc.beginPath();
            gc.moveTo(points.get(0)[0], points.get(0)[1]);
            for (int i = 1; i < points.size(); i++) {
                gc.lineTo(points.get(i)[0], points.get(i)[1]);
            }
            gc.stroke();
            gc.restore();
        }

        //Hovedet tegnes til sidst, så det ligger oven på kroppen
        gc.save();
        gc.translate(headX, headY);
        gc.rotate(headAngle(snake, progress) + 180);
        gc.drawImage(head, -cell / 2.0, -cell / 2.0, cell, cell);
        gc.restore();
    }

    // ---------- hjælpemetoder ----------

    /** Tilføjer et punkt, medmindre det ligger oven i det forrige (giver pæne runde hjørner). */
    private void addPoint(List<double[]> points, double x, double y) {
        if (!points.isEmpty()) {
            double[] last = points.get(points.size() - 1);
            if (Math.abs(last[0] - x) < 0.01 && Math.abs(last[1] - y) < 0.01) return;
        }
        points.add(new double[]{x, y});
    }

    // Giver x-koordinaten (i pixels) for midten af et felt
    private double centerX(Cell c) { return c.getX() * cell + cell / 2.0; }

    // Giver y-koordinaten (i pixels) for midten af et felt
    private double centerY(Cell c) { return c.getY() * cell + cell / 2.0; }

    // Finder et tal mellem from og to: t = 0 giver from, t = 1 giver to, t = 0.5 giver midt imellem
    private double lerp(double from, double to, double t) {
        return from + (to - from) * t;
    }

    private double headAngle(Snake snake, double progress) {
        double from = angle(snake.getPreviousDirection());
        double to = angle(snake.getDirection());

        // Drej den korteste vej rundt (fx 270 -> 0 skal være +90, ikke -270)
        double diff = to - from;
        if (diff > 180) diff -= 360;
        if (diff < -180) diff += 360;

        // Blød start og slutning på drejet (smoothstep)
        double t = progress * progress * (3 - 2 * progress);
        return from + diff * t;
    }

    private double angle(Direction d) {
        return switch (d) {
            case UP -> 0;
            case RIGHT -> 90;
            case DOWN -> 180;
            case LEFT -> 270;
        };
    }
}
