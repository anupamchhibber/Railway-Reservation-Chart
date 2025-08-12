
package railway.reservation.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    TextField t1, t2;
    Label l1, l2;
    Button b1, b2, b3;
    GridBagLayout gb1;
    GridBagConstraints gb2;
    Font f1, f2;
    
    public Login(){
        
        super("Login portal");
        
         getContentPane().setBackground(Color.pink);
        
        f1 = new Font("TimesRoman",Font.BOLD,20);
        f2 = new Font("TimesRoman",Font.BOLD,15);
		
        gb1=new GridBagLayout(); 
	gb2=new GridBagConstraints();
        setLayout(gb1); 
	
        l1 = new Label("Username");
        l1.setFont(f1);
	
        l2 = new Label("Password");
        l2.setFont(f1);

	
        t1 = new TextField(15); 
	t2 = new TextField(15); 
        t2.setEchoChar('*');
	
	b1 = new Button("Reset");
        b1.setFont(f2);
        
		
        b2 = new Button("Submit");
        b2.setFont(f2);
        
		
        b3 = new Button("Close");
	b3.setFont(f2);
         
		
        gb2.gridx=0;
	gb2.gridy=0; 
        gb1.setConstraints(l1,gb2);
	add(l1);
        
	gb2.gridx=2;
        gb2.gridy=0;
	gb1.setConstraints(t1,gb2);
        add(t1);
		
	gb2.gridx=0;
        gb2.gridy=2;
	gb1.setConstraints(l2,gb2);
        add(l2);

	gb2.gridx=2;
        gb2.gridy=2;
        gb1.setConstraints(t2,gb2);
	add(t2);
				
	
	gb2.gridx=2;
        gb2.gridy=8;
	gb1.setConstraints(b1,gb2);
        add(b1);

        gb2.gridx=2;
	gb2.gridy=5;
        gb1.setConstraints(b2,gb2);
	add(b2);
	
        gb2.gridx=2;
	gb2.gridy=19;
        gb1.setConstraints(b3,gb2);
	add(b3);
        

        b1.addActionListener(this);
        b2.addActionListener(this);
	b3.addActionListener(this);
                
        setVisible(true);   
        setSize(800,250); 
        setLocation(400,300);   
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==b1){
          
            t1.setText("");  
            t2.setText(""); 
	}
        if(ae.getSource()==b3){
            System.exit(0); 
	}
        if(ae.getSource()==b2){
            try{
                conn c1 = new conn();
                
                String s1 = t1.getText();
                String s2 = t2.getText();
            
                String str = "select * from login where username = '"+s1+"' and password = '"+s2+"'";
                ResultSet rs = c1.s.executeQuery(str);  
                
                if(rs.next()){
                    new Welcome();
                    setVisible(false);
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid Login");
                    setVisible(false); 
                }
            
            }catch(Exception e){
            
            }
            
	}
    }        
   
    public static void main(String[] args){
            new Login();
    }
        
    
    
}
      
    
    
    
    
    

