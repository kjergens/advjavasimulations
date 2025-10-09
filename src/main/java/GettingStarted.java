import org.dalton.polyfun.Polynomial;
import org.opensourcephysics.frames.PlotFrame;

/**********************************************
 * This class has example code to help you get familiar with:
 *    1. creating polynomials 
 *    2. plotting polynomials on a plot frame for a given range
 *    3. a method that will be testing in GettingStartedTest.java
 * 
 * Read the code and the comments below to get familiar with PlotFrames and Polynomials.
 * 
 * */
public class GettingStarted {
    public static void main(String[] args) {
        ////////////////////////////////////////
        // Plotting a polynomial
        ///////////////////////////////////////
    
        // Step 1: Create the polynomial, fx = 2x^2 + 3x + 10
        Polynomial fx = new Polynomial(new double[]{10, 3, 2}); // pass in the coefficients

        // Step 2: Create a plot frame (i.e. the chart), and set the points to be connected
        PlotFrame plotFrame = new PlotFrame("x", "y", "Plotting Examples");
        plotFrame.setConnected(true); // connect the points

        // Step 3: Use a loop to plot the polynomial for values 0 through 20
        int range = 20;
        for (int i = 0; i <= range; i++) {
            plotFrame.append(0, i, fx.eval(i));
        }

        // Step 4: Misc. plot frame settings
        plotFrame.setPreferredMinMax(-range, range, 0, fx.eval(range)); // Set the min and max x and y values
        plotFrame.setSize(800, 600); // How big the graph is on the screen
        plotFrame.setDefaultCloseOperation(3); // Make it so x'ing out of the graph stops the program.
        plotFrame.setVisible(true); // Required to show plot frame.
    }

    /** 
     * Unrelated method to show how testing works. See GettingStartedTest.java for the test.
     */
    public static int add(int a, int b) {
        return a + b;
    }

}
