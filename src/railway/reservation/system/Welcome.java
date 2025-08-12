
package railway.reservation.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Welcome extends JFrame {
    
    public static void main(String[] args) {
        new Welcome().setVisible(true);
    }
    
public Welcome() {
        super("RAILWAY RESERVATION CHART");
        Page();
    }

    
    private void Page() {
	
        setForeground(Color.CYAN);
        setLayout(null); 

        JLabel NewLabel = new JLabel("");
	NewLabel.setIcon(new ImageIcon(ClassLoader.getSystemResource("railway/reservation/system/wallpaper/Mainframe.png")));
	NewLabel.setBounds(160, 0, 1120, 1100); 
	add(NewLabel); 
        
        JLabel railway = new JLabel("TRAINS ROUTE");
	railway.setForeground(Color.BLUE);
        railway.setFont(new Font("Tahoma", Font.PLAIN, 36));
	railway.setBounds(300, 60, 900, 55);
	NewLabel.add(railway);
		
		
        JMenuBar menuBar = new JMenuBar();
	setJMenuBar(menuBar);
		
        JMenu OPTIONS = new JMenu("OPTIONS");
        OPTIONS.setForeground(Color.BLUE);
	menuBar.add(OPTIONS);
		
        JMenuItem trainchart = new JMenuItem("TRAIN_CHART");
	OPTIONS.add(trainchart);
		
	JMenuItem ReservationDetails = new JMenuItem("PASSENGER'S ENTRY");
	OPTIONS.add(ReservationDetails);
		
	JMenuItem PassengerDetails = new JMenuItem("JOURNEY_DETAILS");
	OPTIONS.add(PassengerDetails);
		
	JMenuItem SectorDetails_1 = new JMenuItem("PAYMENT_DETAILS");
	OPTIONS.add(SectorDetails_1);
		
	JMenuItem Cancellation = new JMenuItem("CANCELLATION");
	OPTIONS.add(Cancellation);
		
	
        
		
	trainchart.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                new TRAIN_CHART();
            }
	});
        
	ReservationDetails.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try {
                    new Add_Passenger();
		} catch (Exception e) {
                    e.printStackTrace();
		} 
            }
	});
		
        PassengerDetails.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try {
                    new Journey_Details();
                } catch (Exception e) {
                    e.printStackTrace();
		}
            }
	});
		
        SectorDetails_1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                try {
                    new Payment_Details();
		} catch (Exception e) {
                    e.printStackTrace();
		}
            }
	});
		
        Cancellation.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                new Cancel();
            }
	});
		
        setSize(1950,1090);
	setVisible(true);
    }
}

