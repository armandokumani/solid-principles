
import java.awt.*;
import javax.swing.JComponent;

public class Shape extends JComponent {


	private int xUpperLeftCorner = 50;
	private int yUpperLeftCorner = 50;
	private int width = 100;
	private int height = 150;
	private Rectangle rect;

	public Shape() {
		this.rect = new Rectangle(xUpperLeftCorner, yUpperLeftCorner, width, height);
	}


	public void draw() {

		repaint(rect);
	}


	@Override
	public void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.draw(rect);
	}


}