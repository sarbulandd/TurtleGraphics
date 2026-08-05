import uk.ac.leedsbeckett.oop.OOPGraphics;

import java.awt.*;
import java.util.Objects;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Arrays;
import java.util.Objects;
import javax.imageio.ImageIO;
import java.math.*;
import java.awt.Polygon;
import javax.swing.JFrame;


public class TurtleGraphics extends OOPGraphics
{

    @Override
    public void processCommand(String command)
    {

        String[] sut = command.split(" ");

        //String parameter is the text typed into the OOPGraphics JTextfield
        //lands here if return was pressed or "ok" JButton clicked

        //TO DO

        switch(sut[0])
        {
            case "penup":
                penUp();
                break;
            case "pendown":
                penDown();
                break;
            case "about":
                about();
                break;
            case "forward":
                forward(sut[1]);
                break;
            case "backward":
                int backwardValue = -Integer.parseInt(sut[1]);
                forward(backwardValue);
                break;
            case "turnright":
                turnRight(sut[1]);
                break;
            case "turnleft":
                turnLeft(sut[1]);
                break;
            case "reset":
                reset();
                penDown();
                break;
            case "clear":
                clear();
                break;
            case "black":
                PenColour = Color.black;
                break;
            case "green":
                PenColour = Color.green;
                break;
            case "red":
                PenColour = Color.red;
                break;
            case "white":
                PenColour = Color.white;
                break;
            case "penwidth":
                setStroke(Integer.parseInt(sut[1]));
                break;
            case "square":
                for (int i = 0; i <= 3; i++)
                {
                forward(sut[1]);
                turnRight();
                }
                break;
            case "pencolour":
                int r = Integer.parseInt(sut[1]);
                int g = Integer.parseInt(sut[2]);
                int b = Integer.parseInt(sut[3]);
                setPenColour(new Color(r, g, b));
                break;
            case "triangle":
                turnRight(30);
                forward(sut[1]);
                turnLeft(120);
                forward(sut[1]);
                turnLeft(120);
                forward(sut[1]);
                turnLeft(150);
                break;
        }
    }

    public void about()
    {
        super.about(); //AHMED

        setTurtleSpeed(1);
        setStroke(5);
        reset();
        penUp();
        turnRight();
        forward(200);
        turnLeft();
        forward(95);
        penDown();
        forward(50);
        turnRight(180);
        forward(50);
        turnRight(90);
        forward(20);
        turnRight(90);
        forward(50);
        turnRight(180);
        forward(25);
        turnLeft(90);
        forward(20);

        turnRight(90);
        forward(25);
        turnRight(90);
        penUp();
        forward(35);
        penDown();
        turnRight(90);
        forward(50);
        turnRight(180);
        forward(25);
        turnRight(90);
        forward(20);
        turnRight(90);
        forward(25);
        turnRight(180);
        forward(50);

        turnRight(90);
        penUp();
        forward(15);
        penDown();
        turnRight(90);
        forward(50);
        turnRight(180);
        forward(50);
        turnRight(90);
        forward(10);
        turnRight(90);
        forward(25);
        turnRight(180);
        forward(25);
        turnRight(90);
        forward(10);
        turnRight(90);
        forward(50);
        penUp();
        turnLeft();
        forward(15);
        penDown();
        forward(20);
        turnRight(180);
        forward(20);
        turnRight(90);
        forward(25);
        turnRight(90);
        forward(20);
        turnRight(180);
        forward(20);
        turnRight(90);
        forward(25);
        turnRight(90);
        forward(20);
        penUp();

        forward(15);
        penDown();
        forward(20);
        turnRight();
        forward(50);
        turnRight();
        forward(20);
        turnRight();
        forward(50);
        reset();











    }

}
