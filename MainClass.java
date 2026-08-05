import java.awt.FlowLayout;
import javax.swing.JFrame;

public class MainClass extends TurtleGraphics
{
    public static void main(String[] args)
    {
        new MainClass();                             //create instance of class that extends OOPGraphics (could be separate class without main), gets out of static context

    }

    public MainClass()
    {
        JFrame MainFrame = new JFrame();                          //create a frame to display the turtle panel on
        MainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Make sure the app exits when closed
        MainFrame.setLayout(new FlowLayout());                    //not strictly necessary
        MainFrame.add(this);                                      //"this" is this object that extends turtle graphics so we are adding a turtle graphics panel to the frame
        MainFrame.pack();                                         //set the frame to a size we can see
        MainFrame.setVisible(true);                               //now display it
        penDown();
    }


    public void processCommand(String command)                    //this method must be provided because OOPGraphics will call it when it's JTextField is used
    {
        super.processCommand(command);


    }
}