/* Lab 9 Shapes
   Create a Shape.java, Rectangle.java, and Square.java files
   follow directions in https://docs.google.com/document/d/1Nz7sxNzPVuQED6sLysOaaq6Z1M-pxlrPKdyo21LHmEk/edit?tab=t.0
*/

import javax.swing.*;     // JComponents
import java.awt.event.*;  // click events
import java.awt.*;        // colors
import java.util.*;       // for input


@SuppressWarnings("serial")
public class MyGUI extends JFrame {
    // add GUI components as instance variables
	JPanel drawingPanel;
	Graphics g;
	private int x;
	private int y;
	private int x2;
	private int y2;
        
    // Constructor sets up GUI
    public MyGUI() {
    	setTitle("Drawing Shapes");
        setSize(500, 500);
        getContentPane().setLayout(new FlowLayout()); 
        
        // Input panel with labels and spinners for x, y, width, height===================
        JPanel inputPanel = new JPanel();
        getContentPane().add(inputPanel);
        
        JLabel lblNewLabel = new JLabel("x pos");
        inputPanel.add(lblNewLabel);
        
        JSpinner xPosSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 490, 1));
        inputPanel.add(xPosSpinner);
        
        Component horizontalStrut = Box.createHorizontalStrut(10);
        inputPanel.add(horizontalStrut);
        
        JLabel lblNewLabel_1 = new JLabel("y pos");
        inputPanel.add(lblNewLabel_1);
        
        JSpinner yPosSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 370, 1));
        inputPanel.add(yPosSpinner);
        
        Component horizontalStrut_1 = Box.createHorizontalStrut(35);
        inputPanel.add(horizontalStrut_1);
        
        JLabel lblNewLabel_2 = new JLabel("<html><center>width<br><small>square length</small></center></html>");
        inputPanel.add(lblNewLabel_2);
        
        JSpinner widthSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 300, 1));
        inputPanel.add(widthSpinner);
        
        Component horizontalStrut_2 = Box.createHorizontalStrut(10);
        inputPanel.add(horizontalStrut_2);
        
        JLabel lblNewLabel_3 = new JLabel("height");
        inputPanel.add(lblNewLabel_3);
        
        JSpinner heightSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 300, 1));
        inputPanel.add(heightSpinner);
        
        // Button panel with buttons for Rectangle, Square, and Clear========================
        JPanel buttonPanel = new JPanel();
        getContentPane().add(buttonPanel);
        
        JButton RectangleButton = new JButton("Rectangle");
        RectangleButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
				Graphics g = drawingPanel.getGraphics();
				int x = (int) xPosSpinner.getValue();
				int y = (int) yPosSpinner.getValue();
				int width = (int) widthSpinner.getValue();
				int height = (int) heightSpinner.getValue();
				
				if(width == 0 && height == 0)
				{
					x = 100; y = 100;
					width = 50; height = 100;
					xPosSpinner.setValue(x);
					yPosSpinner.setValue(y);
					widthSpinner.setValue(width);
					heightSpinner.setValue(height);
				}
				Rectangle r = new Rectangle(x, y, width, height);
				r.draw(g, Color.RED);
        	}
        });
        buttonPanel.add(RectangleButton);
        
        Component horizontalStrut_3 = Box.createHorizontalStrut(10);
        buttonPanel.add(horizontalStrut_3);
        
        JButton squareButton = new JButton("Square");
        squareButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
				Graphics g = drawingPanel.getGraphics();
				int x = (int) xPosSpinner.getValue();
				int y = (int) yPosSpinner.getValue();
				int length = (int) widthSpinner.getValue();
				
				if(length == 0)
				{
					x = 200; y = 100;
					length = 50;
					xPosSpinner.setValue(x);
					yPosSpinner.setValue(y);
					widthSpinner.setValue(length);
				}
				Square s = new Square(x, y, length);
				s.draw(g, Color.BLACK);
        	}
        });
        buttonPanel.add(squareButton);
        
        JButton clearButton = new JButton("CLEAR");
        clearButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		drawingPanel.repaint();
        		
        		xPosSpinner.setValue(0);
        		yPosSpinner.setValue(0);
        	    widthSpinner.setValue(0);
        	    heightSpinner.setValue(0);
        	}
        });
        
        Component horizontalStrut_4 = Box.createHorizontalStrut(85);
        buttonPanel.add(horizontalStrut_4);
        buttonPanel.add(clearButton);
        
        // Drawing panel where shapes will be drawn===========================================
        drawingPanel = new JPanel();
        drawingPanel.addMouseMotionListener(new MouseMotionAdapter() {
        	@Override
        	public void mouseDragged(MouseEvent e) {
        		x2 = e.getX();
        		y2 = e.getY();
        		g = drawingPanel.getGraphics();
        		g.setColor(Color.BLUE);
        		g.drawLine(x, y, x2, y2);
				x = x2;
				y = y2;
				xPosSpinner.setValue(x);
				yPosSpinner.setValue(y);
        	}
        });
        drawingPanel.addMouseListener(new MouseAdapter() {
        	@Override
        	public void mousePressed(MouseEvent e) {
        		Graphics g = drawingPanel.getGraphics();
				x = e.getX();
				y = e.getY();
				
				xPosSpinner.setValue(x);
				yPosSpinner.setValue(y);
        	}
        });
        drawingPanel.setPreferredSize(new Dimension (500, 400));
        drawingPanel.setBackground(Color.WHITE);
        getContentPane().add(drawingPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
    }// end constructor
    
    public static void main(String[] args) {
         // call constructor to set up GUI
         MyGUI g = new MyGUI();
         g.setVisible(true);
    }
}
