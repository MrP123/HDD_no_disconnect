package main;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Gui {

	private JFrame frame;
	private JList<File> list;
	private JTextField filename;
	private JTextField interval;
	
	private JTextField statusField;
	
	private List<File> drives;
	private List<File> filesToCreate = new ArrayList<File>();
	
	private Thread thread;
	private boolean running = false;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Gui window = new Gui();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Gui() {
		initialize();
		
		thread = new Thread("Main Thread"){
			
			public void run(){
				while(running){
					try{
						for(File f : filesToCreate) f.createNewFile();
						sleep(Integer.parseInt(interval.getText()) * 1000);
						
						for(File f : filesToCreate) f.delete();
						sleep(Integer.parseInt(interval.getText()) * 1000);
					}catch(Exception e){
						e.printStackTrace();
					}
				}
			}
		};
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setLocationRelativeTo(null);
		frame.setPreferredSize(new Dimension(400, 400));
		frame.pack();
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel panel = new JPanel();
		panel.setSize(new Dimension(400, 400));
		panel.setLayout(null);
		frame.getContentPane().add(panel, BorderLayout.CENTER);
		
		list = new JList<File>(genListData());
		list.setSize(150, 150);
		list.setLocation(20, 45);
		list.setLayoutOrientation(JList.VERTICAL);
		panel.add(list);
		
		JLabel listLbl = new JLabel("Laufwerke:");
		listLbl.setFont(new Font("Tahoma", Font.BOLD, 13));
		listLbl.setSize(150, 20);
		listLbl.setLocation(20, 15);
		panel.add(listLbl);
		
		JLabel txtLbl = new JLabel("Dateiname:");
		txtLbl.setFont(new Font("Tahoma", Font.BOLD, 13));
		txtLbl.setSize(150, 20);
		txtLbl.setLocation(200, 15);
		panel.add(txtLbl);
		
		filename = new JTextField();
		filename.setSize(150, 20);
		filename.setLocation(200, 45);
		filename.setText("tempFile.nodcon");
		filename.setColumns(10);
		panel.add(filename);
				
		JLabel intervalLbl = new JLabel("Interval in Sekunden:");
		intervalLbl.setFont(new Font("Tahoma", Font.BOLD, 13));
		intervalLbl.setSize(150, 20);
		intervalLbl.setLocation(200, 105);
		panel.add(intervalLbl);
		
		interval = new JTextField();
		interval.setSize(150, 20);
		interval.setLocation(200, 135);
		interval.setText("300");
		interval.setColumns(10);
		panel.add(interval);
		
		JButton startBtn = new JButton("START");
		startBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent paramActionEvent) {
				start();
			}
		});
		startBtn.setFont(new Font("Tahoma", Font.BOLD, 13));
		startBtn.setSize(90, 25);
		startBtn.setLocation(50, 235);
		panel.add(startBtn);
		
		JButton stoppBtn = new JButton("STOPP");
		stoppBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent paramActionEvent) {
				stop();
			}
		});
		stoppBtn.setFont(new Font("Tahoma", Font.BOLD, 13));
		stoppBtn.setSize(90, 25);
		stoppBtn.setLocation(244, 235);
		panel.add(stoppBtn);
		
		statusField = new JTextField("Status:");
		statusField.setSize(354, 20);
		statusField.setLocation(20, 290);
		statusField.setEditable(false);
		statusField.setColumns(10);
		panel.add(statusField);
	}
	
	private void start(){
		statusField.setText("Status: Aktiv!");
		drives = list.getSelectedValuesList();
		
		for(File f : drives){
			File newFile = new File(f.getAbsolutePath() + "\\" + filename.getText());
			filesToCreate.add(newFile);
		}
		
		running = true;
		thread.start();
	}
	
	private void stop(){
		statusField.setText("Status: Angehalten!");
		
		running = false;
		for(File f : filesToCreate) f.delete();
	}
	
	private File[] genListData(){
		return File.listRoots();
	}
}
