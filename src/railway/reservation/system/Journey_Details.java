
package railway.reservation.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class Journey_Details extends JFrame {
    
    
    JTable table;
    JLabel ReservationDetails,tname,tcode,Jnytime,jnyday,Source,Destination,label,label1;
    JButton Show;
    
    public static void main(String[] args){
        new Journey_Details();
    }
    
    
    public Journey_Details(){
        
        setTitle("JOURNEY_DETAILS");
	getContentPane().setBackground(Color.cyan);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	setLayout(null);
		
	Source = new JLabel("SOURCE");
	Source.setFont(new Font("Tahoma", Font.PLAIN, 19));
	Source.setBounds(60, 100, 150, 27);
	add(Source);
	
        Destination = new JLabel("DESTINATION");
	Destination.setFont(new Font("Tahoma", Font.PLAIN, 19));
	Destination.setBounds(350, 100, 150, 27);
	add(Destination);
		
	
		
	Show = new JButton("SHOW");
	Show.setBounds(680, 100, 100, 30);
	add(Show);

	setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		
	ReservationDetails = new JLabel("JOURNEY DETAILS");
	ReservationDetails.setForeground(Color.BLUE);
	ReservationDetails.setFont(new Font("Tahoma", Font.PLAIN, 31));
	ReservationDetails.setBounds(280, 27, 359, 31);
	add(ReservationDetails);
		
	tcode = new JLabel("TRAIN_CODE");
	tcode.setFont(new Font("Tahoma", Font.PLAIN, 13));
	tcode.setBounds(79, 270, 83, 20);
	add(tcode);
		
	tname = new JLabel("TRAIN_NAME");
	tname.setFont(new Font("Tahoma", Font.PLAIN, 13));
	tname.setBounds(172, 270, 71, 20);
	add(tname);
		
        Jnytime = new JLabel("JNY_TIME");
	Jnytime.setFont(new Font("Tahoma", Font.PLAIN, 13));
	Jnytime.setBounds(297, 270, 103, 20);
	add(Jnytime);
		

        jnyday = new JLabel("JNY_DAY");
	jnyday.setFont(new Font("Tahoma", Font.PLAIN, 13));
	jnyday.setBounds(390, 270, 94, 20);
	add(jnyday);
		
	Source = new JLabel("SOURCE");
	Source.setFont(new Font("Tahoma", Font.PLAIN, 13));
	Source.setBounds(494, 270, 83, 20);
	add(Source);
		
	Destination = new JLabel("DESTINATION");
	Destination.setFont(new Font("Tahoma", Font.PLAIN, 13));
	Destination.setBounds(613, 270, 94, 20);
	add(Destination);
		
	
        
	String[] items1 =  {"BANGALORE", "MUMBAI", "CHENNAI", "PATNA","DELHI","HYDERABAD"};
	JComboBox comboBox = new JComboBox(items1);
	comboBox.setBounds(150, 100, 150, 27);
	add(comboBox);
		
		
	String[] items2 =  {"BANGALORE", "MUMBAI", "CHENNAI", "PATNA","DELHI","HYDERABAD"};
	JComboBox comboBox_1 = new JComboBox(items2);
	comboBox_1.setBounds(500, 100, 150, 27);
	add(comboBox_1);
        
        
	//table = new JTable();
	                //  table.setBounds(38, 310, 770, 130);
                         //table.setModel(DbUtils.resultSetToTableModel(rs));
	                // add(table);
		
		
	Show.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
		try{
                    String src  = (String) comboBox.getSelectedItem();
                    String dst  = (String) comboBox_1.getSelectedItem();
                    
                    conn c = new conn();
                    
                    String str = "select t_code as TRAIN_CODE,tname as NAME,jny_time as TIME,jnyday as DAYS,src as SOURCE_ST,dst as DESTINATION from reservation where src = '"+src+"' and dst = '"+dst+"'";
                    ResultSet rs=c.s.executeQuery(str);
           
                    final JFrame frame = new JFrame("journey details");
          frame.setBounds(100, 100, 800, 600);
        //  frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        final JPanel panel = new JPanel();
        //final TableModel tableModel = buildTableModel(rs);
       // final JTable table = new JTable(tableModel);
      
          final JTable table = new JTable();
	                 // table.setBounds(38, 310, 770, 130);
                          table.setModel(DbUtils.resultSetToTableModel(rs));
                         // add(table);
        panel.add(new JScrollPane(table));
        frame.getContentPane().add(panel);

        frame.setVisible(true); 
                   			
         	
		}catch(Exception e){}
            }
	});
		
	setSize(860,600);
        setLocation(400,200);
	setVisible(true);
		
    }
    
}
