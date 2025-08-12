
package railway.reservation.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Cancel extends JFrame {
    
     private JTextField textField_1,textField_2,textField_3,textField_4, textField_5;
     
      public static void main(String[] args) {
        new Cancel();
    }
      
      public Cancel() {
          
          setTitle("CANCELLING THE TICKETS");
	getContentPane().setBackground(Color.WHITE);
	setBounds(100, 100, 801, 472);
	setLayout(null);
		
	JLabel Cancellation = new JLabel("CANCELLATION");
	Cancellation.setFont(new Font("Tahoma", Font.PLAIN, 31));
	Cancellation.setBounds(185, 24, 259, 38);
	add(Cancellation);
		
	
        
		
	
		
	JLabel CancellationNo = new JLabel("CANCELLATION NO");
	CancellationNo.setFont(new Font("Tahoma", Font.PLAIN, 17));
	CancellationNo.setBounds(60, 150, 150, 27);
	add(CancellationNo);
		
	JLabel CancellationDate = new JLabel("CANCELLATION DATE");
	CancellationDate.setFont(new Font("Tahoma", Font.PLAIN, 17));
	CancellationDate.setBounds(60, 200, 180, 27);
	add(CancellationDate);
        
        JLabel Ticketid = new JLabel("TICKET_ID");
	Ticketid.setFont(new Font("Tahoma", Font.PLAIN, 17));
	Ticketid.setBounds(60, 250, 150, 27);
	add(Ticketid);
		
	JLabel pnr_no = new JLabel("PNR_NO");
	pnr_no.setFont(new Font("Tahoma", Font.PLAIN, 17));
	pnr_no.setBounds(60, 350, 140, 27);
	add(pnr_no);
		
	JLabel t_code = new JLabel("TRAIN_CODE");
	t_code.setFont(new Font("Tahoma", Font.PLAIN, 17));
	t_code.setBounds(60, 300, 150, 27);
	add(t_code);
		
	JButton Cancel = new JButton("CANCEL");
	Cancel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        Cancel.setBackground(Color.BLACK);
        Cancel.setForeground(Color.WHITE);
	Cancel.setBounds(250, 400, 150, 30);
	add(Cancel);
		
	
	
        textField_1 = new JTextField();
	textField_1.setBounds(250, 150, 150, 27);
	add(textField_1);
		
	textField_2 = new JTextField();
	textField_2.setBounds(250, 200, 150, 27);
	add(textField_2);
	
        textField_3 = new JTextField();
	textField_3.setBounds(250, 250, 150, 27);
	add(textField_3);
		
	textField_4 = new JTextField();
	textField_4.setBounds(250, 300, 150, 27);
	add(textField_4);
        
        textField_5 = new JTextField();
	textField_5.setBounds(250, 350, 150, 27);
	add(textField_5);
	
        Cancel.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
		
                
		String cancellation_no = textField_1.getText();
		String cancellation_date = textField_2.getText();
		String pnr_no = textField_3.getText();
		String t_code = textField_4.getText();
		String ticket_id= textField_5.getText();			
					
		try{	
                    conn c = new conn();
                    String str = "INSERT INTO cancellation values( '"+cancellation_no+"', '"+cancellation_date+"', '"+pnr_no+"', '"+t_code+"', '"+ticket_id+"')";
		
                    c.s.executeUpdate(str);
                    JOptionPane.showMessageDialog(null,"Ticket Canceled");
                    setVisible(false);
						
		}catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
			
	setSize(860,500);
	setVisible(true);
        setLocation(400,200);
    
        
    }
}
