package com.EmployeeManagmentSystem.EmployeeManagmentSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;

public class AddEmployeejframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField addName;
	private JTextField addAge;
	private JTextField addNumber;
	private JTextField addPlace;
	private JTextField Addid;
	private JTextField addWork;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddEmployeejframe frame = new AddEmployeejframe();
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
	public AddEmployeejframe() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 786, 531);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		addName = new JTextField();
		addName.setBounds(342, 101, 286, 43);
		contentPane.add(addName);
		addName.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Add Employee");
		lblNewLabel.setBounds(269, -16, 152, 52);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblNewLabel);
		
		addAge = new JTextField();
		addAge.setBounds(342, 155, 286, 43);
		addAge.setColumns(10);
		contentPane.add(addAge);
		
		addNumber = new JTextField();
		addNumber.setBounds(342, 209, 286, 43);
		addNumber.setColumns(10);
		contentPane.add(addNumber);
		
		addPlace = new JTextField();
		addPlace.setBounds(342, 272, 286, 43);
		addPlace.setColumns(10);
		contentPane.add(addPlace);
		
		Addid = new JTextField();
		Addid.setColumns(10);
		Addid.setBounds(342, 47, 286, 43);
		contentPane.add(Addid);
		
		addWork = new JTextField();
		addWork.setColumns(10);
		addWork.setBounds(342, 338, 286, 43);
		contentPane.add(addWork);
		
		JLabel lblNewLabel_1 = new JLabel("ID ->");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1.setBounds(80, 47, 227, 43);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("NAME ->");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1_1.setBounds(80, 101, 227, 43);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("AGE ->");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1_2.setBounds(80, 155, 227, 43);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("NUMBER - >");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1_3.setBounds(80, 209, 227, 43);
		contentPane.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("PLACE - >");
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1_4.setBounds(80, 272, 227, 43);
		contentPane.add(lblNewLabel_1_4);
		
		JLabel lblNewLabel_1_5 = new JLabel("WORKING STATUS  ->");
		lblNewLabel_1_5.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1_5.setBounds(80, 338, 227, 43);
		contentPane.add(lblNewLabel_1_5);

		JTextPane textPane = new JTextPane();
		textPane.setFont(new Font("Tahoma", Font.BOLD, 20));
		textPane.setBounds(553, 408, 162, 43);
		contentPane.add(textPane);
		
		JButton btnNewButton = new JButton("ADD Data");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = new EmployeeManagement().addEmployee(Integer.parseInt(Addid.getText()), addName.getText(), Integer.parseInt(addAge.getText()), Integer.parseInt(addNumber.getText()),addPlace.getText(),addWork.getText());
				textPane.setText(str);
			}
		});
		btnNewButton.setBounds(179, 408, 296, 43);
		contentPane.add(btnNewButton);
	}
}
