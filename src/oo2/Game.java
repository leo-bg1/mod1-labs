package oo2;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JFrame;

public class Game extends Canvas {

    // Create an empty ArrayList that stores Shape objects
    ArrayList<Shape> shapes = new ArrayList<>();

    public static void main(String[] args) {

        // Set the world height and width
        Shape.setWorld(300, 400);

        // Start the game
        new Game();
    }

    Game() {
        JFrame frame = new JFrame();

        this.setSize(500, 500);
        frame.add(this);
        frame.pack();
        frame.setVisible(true);

        // Add three Shape objects to the ArrayList
        shapes.add(new Shape(
                30, 30, 20, 30, 5, 3,
                ShapeType.Rectangle));

        shapes.add(new Shape(
                30, 50, 20, 15, 3, 2,
                ShapeType.Oval));

        shapes.add(new Shape(
                40, 60, 30, 20, 2, 3,
                ShapeType.Oval));

        // Create a timer
        Timer timer = new Timer();

        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        // Run the timer every 50 milliseconds
        timer.schedule(timerTask, 0, 50);

        // Stop the timer when the window closes
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                timer.cancel();
                timerTask.cancel();
            }
        });
    }

    public void draw() {
        // Ask Java to redraw the window
        this.repaint();
    }

    public void paint(Graphics g) {

        // Draw the red background
        g.setColor(Color.RED);
        g.fillRect(0, 0, Shape.worldW, Shape.worldH);

        // Draw the black border
        g.setColor(Color.BLACK);
        g.drawRect(1, 1, Shape.worldW, Shape.worldH);

        // Draw each shape in blue
        g.setColor(Color.BLUE);

        for (Shape shape : shapes) {

            // Move the shape
            shape.move();

            // Draw the correct shape
            if (shape.getShapeType() == ShapeType.Oval) {
                g.fillOval(
                        shape.x, shape.y,
                        shape.w, shape.h);

            } else if (shape.getShapeType()
                    == ShapeType.Rectangle) {

                g.fillRect(
                        shape.x, shape.y,
                        shape.w, shape.h);
            }
        }
    }
}