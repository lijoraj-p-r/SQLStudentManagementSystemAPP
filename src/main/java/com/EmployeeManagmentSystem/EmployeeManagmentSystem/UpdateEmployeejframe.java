package com.EmployeeManagmentSystem.EmployeeManagmentSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Color;

public class UpdateEmployeejframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField IDBOX;
	private JTextField MOdifyDataBox;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateEmployeejframe frame = new UpdateEmployeejframe();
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
	public UpdateEmployeejframe() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 537);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UpdateEmployeeDetails");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 21));
		lblNewLabel.setBounds(164, 34, 259, 47);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Update Name");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = new EmployeeManagement().updateEmployee(Integer.parseInt(IDBOX.getText()), "A", MOdifyDataBox.getText() );
				textField.setText(str);
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(32, 364, 173, 23);
		contentPane.add(btnNewButton);
		
		JButton btnUpdatephone = new JButton("Update Phone");
		btnUpdatephone.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = new EmployeeManagement().updateEmployee(Integer.parseInt(IDBOX.getText()), "B", MOdifyDataBox.getText() );
				textField.setText(str);
			}
		});
		btnUpdatephone.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnUpdatephone.setBounds(238, 364, 185, 23);
		contentPane.add(btnUpdatephone);
		
		JButton btnUpdateplace = new JButton("Update Place");
		btnUpdateplace.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = new EmployeeManagement().updateEmployee(Integer.parseInt(IDBOX.getText()), "C", MOdifyDataBox.getText() );
				textField.setText(str);
			}
		});
		btnUpdateplace.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnUpdateplace.setBounds(440, 364, 173, 23);
		contentPane.add(btnUpdateplace);
		
		JLabel lblNewLabel_1 = new JLabel("Select field to update:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_1.setBounds(86, 306, 365, 28);
		contentPane.add(lblNewLabel_1);
		
		IDBOX = new JTextField();
		IDBOX.setFont(new Font("Tahoma", Font.BOLD, 18));
		IDBOX.setBounds(238, 112, 173, 38);
		contentPane.add(IDBOX);
		IDBOX.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Enter ID:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2.setBounds(107, 116, 125, 23);
		contentPane.add(lblNewLabel_2);
		
		MOdifyDataBox = new JTextField();
		MOdifyDataBox.setFont(new Font("Tahoma", Font.PLAIN, 19));
		MOdifyDataBox.setBounds(127, 222, 382, 38);
		contentPane.add(MOdifyDataBox);
		MOdifyDataBox.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Enter Data to modify");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_3.setBounds(117, 173, 259, 38);
		contentPane.add(lblNewLabel_3);
		
		textField = new JTextField();
		textField.setBounds(86, 427, 510, 47);
		contentPane.add(textField);
		textField.setColumns(10);

	}
}
