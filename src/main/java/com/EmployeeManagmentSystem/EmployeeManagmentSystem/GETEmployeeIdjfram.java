package com.EmployeeManagmentSystem.EmployeeManagmentSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;

public class GETEmployeeIdjfram extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel getdetailsvar;
	private JTextField inputbox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GETEmployeeIdjfram frame = new GETEmployeeIdjfram();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GETEmployeeIdjfram() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 582, 456);
		getdetailsvar = new JPanel();
		getdetailsvar.setBackground(Color.GRAY);
		getdetailsvar.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(getdetailsvar);
		getdetailsvar.setLayout(null);
		
		JTextArea getEmployeeDisplayvar = new JTextArea();
		getEmployeeDisplayvar.setFont(new Font("Monospaced", Font.PLAIN, 18));
		getEmployeeDisplayvar.setBounds(25, 148, 519, 242);
		getdetailsvar.add(getEmployeeDisplayvar);
		
		JLabel emploaybannertop = new JLabel("GETemployeeId");
		emploaybannertop.setFont(new Font("Tahoma", Font.PLAIN, 20));
		emploaybannertop.setBounds(189, 23, 205, 38);
		getdetailsvar.add(emploaybannertop);

		inputbox = new JTextField();
		inputbox.setFont(new Font("Tahoma", Font.PLAIN, 17));
		inputbox.setBounds(256, 84, 184, 30);
		getdetailsvar.add(inputbox);
		inputbox.setColumns(10);
		
		JButton btnNewButton = new JButton("GETDetails");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int input1 = Integer.parseInt(inputbox.getText());
				String str = new EmployeeManagement().getEmployeeById(input1);
				getEmployeeDisplayvar.append(str);
			}
		});
		btnNewButton.setFont(new Font("Trebuchet MS", Font.PLAIN, 20));
		btnNewButton.setBounds(78, 80, 137, 23);
		getdetailsvar.add(btnNewButton);
		

	}
}
