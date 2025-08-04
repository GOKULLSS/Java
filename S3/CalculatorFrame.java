import java.awt.event.*;
import javax.swing.*;
class CalculatorFrame extends JFrame implements ActionListener
{
     private JLabel l1;
     private JButton b1;
     private JButton b2;
     private JButton b3;
     private JButton b4;
     private JTextField t1;
     private JTextField t2;
     private JLabel l2;
     private JLabel l3;
     private JLabel l4;
     public CalculatorFrame()
     {
        setSize(640,480);
        setLayout(null);
        l1=new JLabel("First number");
        l1.setBounds(50,50,100,50);
        add(l1);
        t1=new JTextField();
        t1.setBounds(250,50,100,50);
        add(t1);
        l2=new JLabel("Second number");
        l2.setBounds(50,150,200,50);
        add(l2);
        t2=new JTextField();
        t2.setBounds(250,150,100,50);
        add(t2);
        b2=new JButton("-");
        b2.setBounds(150,250,60,50);
        add(b2);
        b1=new JButton("+");
        b1.setBounds(50,250,60,50);
        add(b1);
        b3=new JButton("*");
        b3.setBounds(250,250,60,50);
        add(b3);
        b4=new JButton("/");
        b4.setBounds(350,250,60,50);
        add(b4);
        l3=new JLabel("Answer");
        l3.setBounds(50,350,100,50);
        add(l3);
        l4=new JLabel();
        l4.setBounds(250,350,100,50);
        add(l4);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
     }
     public void actionPerformed(ActionEvent e)
     {
        Integer ans=0;
        Integer a=Integer.parseInt(t1.getText());
        Integer b=Integer.parseInt(t2.getText());
        if(e.getSource()==b1)
             ans=a+b;
        else if(e.getSource()==b2)
             ans =a-b;
        else if(e.getSource()==b3)
             ans =a*b;
        else if(e.getSource()==b4)
             ans =a/b;
        l4.setText(ans.toString());
     }
     public static void main(String args[])
     {
        CalculatorFrame t=new CalculatorFrame();
        t.setVisible(true);
     }
}



