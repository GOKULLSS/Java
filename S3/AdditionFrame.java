import java.awt.event.*;
import javax.swing.*;
class AdditionFrame extends JFrame implements ActionListener
{
     private JLabel l1;
     private JButton b1;
     private JTextField t1;
     private JTextField t2;
     private JLabel l2;
     private JLabel l3;
     private JLabel l4;
     public AdditionFrame()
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
        b1=new JButton("Add");
        b1.setBounds(150,250,100,50);
        add(b1);
        l3=new JLabel("Answer");
        l3.setBounds(50,350,100,50);
        add(l3);
        l4=new JLabel();
        l4.setBounds(250,350,100,50);
        add(l4);
        b1.addActionListener(this);
     }
     public void actionPerformed(ActionEvent e)
     {
        Integer a=Integer.parseInt(t1.getText());
        Integer b=Integer.parseInt(t2.getText());
        Integer c=a+b;
        l4.setText(c.toString());
     }
     public static void main(String args[])
     {
        AdditionFrame t=new AdditionFrame();
        t.setVisible(true);
     }
}

