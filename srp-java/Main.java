// Main.java (Modified to use the SRP-compliant structure)
import javax.swing.*;

public class Main {
	public static void main(String[] args) {

		Shape myShape = new Shape(); // The Graphical Component
		// The Computational Component takes the graphical component as input
		GeometricShape geometry = new GeometricShape(myShape);

		JFrame f = new JFrame();
		f.setSize(600, 600);
		f.setContentPane(myShape);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		myShape.draw();					        // APPLICATION 1 (Uses Shape for drawing)
		f.setVisible(true);

		// APPLICATION 2 (Uses GeometricShape for computation)
		System.out.println("Lower Right Corner. X: " + geometry.getXLowerRightCorner()
				+ " Y: " + geometry.getYLowerRightCorner());

	}
}