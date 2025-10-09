import org.opensourcephysics.controls.AbstractSimulation;
import org.opensourcephysics.controls.SimulationControl;
import org.opensourcephysics.display.Circle;
import org.opensourcephysics.display.DrawableShape; // will be used if we add a square
import org.opensourcephysics.frames.PlotFrame;

/**********************************************
 * This class has example code to help you get familiar with:
 *  
 *   1. Create a simulation, i.e. movement in a 2D plane.
 *   2. Review creating a subclass (MovingBallSimulation) from an abstract class (AbstractSimulation)
 */
public class ImprovedMovingBallSimulation extends AbstractSimulation {
    // Attributes (aka Fields/Properties)
    private PlotFrame plotFrame;
    private Circle circle;

    // Default Constructor - set default settings for the attributes.
    public ImprovedMovingBallSimulation() {
        super();  // Call the abstract class' default constructor

        // Instantiate the attributes
        this.plotFrame = new PlotFrame("x", "meters from ground", "Moving Ball");
        this.circle = new Circle();

        // Set the circle's starting position and add it to the plot frame
        circle.setXY(0, 300);
        plotFrame.addDrawable(circle);

        // Misc. plot frame settings
        plotFrame.setVisible(true); // Required to show plot frame.
        plotFrame.setSize(400, 600);
        plotFrame.setDefaultCloseOperation(3); // Make it so x'ing out of the graph stops the program.
        plotFrame.setPreferredMinMax(-100, 100, 0, 300); // Scale of graph.
    }

    /**
     * Required implementation of the abstract method doStep.
     * It is invoked once every 1/10 second until Stop is pressed.
     */
    public void doStep() {
        // Each step, change the y of the circle until it hits the bottom. 
        if (this.circle.getY() > 0) {
            this.circle.setY(circle.getY() - this.control.getInt("Speed"));
        }
    }

    /**
     * OPTIONAL - Override the concrete method reset()
     * Adds options to the Control Panel.
     */
    @Override
    public void reset() {
        this.control.setValue("Height", 300);
		this.control.setValue("Speed", 1);

    }

    /**
     * OPTIONAL - Override the concrete method initialize()
     * Tied to the "Initialize" button. Set starting values.
     */
    @Override
    public void initialize() {

        // Start the ball at this x, y coordinate and add it to the plotframe
        this.circle.setY(this.control.getDouble("Height"));

        // Resize plot frame
        plotFrame.setPreferredMinMax(-100, 100, 0, this.control.getDouble("Height")); // Scale of graph.
        plotFrame.setSize(400,(int)this.control.getDouble("Height") * 2);
        plotFrame.repaint();
    }

    // For convenience add the main method to this class.
    public static void main(String[] args) {
        SimulationControl.createApp(new ImprovedMovingBallSimulation());
    }
}