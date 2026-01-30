Import java.applet.Applet; 
Import java.awt.*; 
Import java.awt.event.*; 
Public class SmartHome extends Applet implements ActionListener { 
    Button on, off; 
    Public void init() { On = new Button(“ON”); 
        Off = new Button(“OFF”); 
        Add(on); 
        Add(off); 
        On.addActionListener(this); 
        Off.addActionListener(this); 
    } 
    Public void actionPerformed(ActionEvent e) { 
        If (e.getSource() == on) 
            setBackground(Color.YELLOW); 
        else 
            setBackground(Color.BLACK); 
    } 
} 