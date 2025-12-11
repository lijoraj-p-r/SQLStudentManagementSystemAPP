package com.EmployeeManagmentSystem.EmployeeManagmentSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class DeleteEmployee extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteEmployee frame = new DeleteEmployee();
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
	public DeleteEmployee() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 654, 531);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Delete Employee");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(182, 11, 221, 42);
		contentPane.add(lblNewLabel);
		
		JLabel lblEnterName = new JLabel("Enter Id of employee to Delete");
		lblEnterName.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblEnterName.setBounds(23, 113, 326, 42);
		contentPane.add(lblEnterName);
		
		textField = new JTextField();
		textField.setBounds(366, 113, 226, 42);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = new EmployeeManagement().deleteEmployee(Integer.parseInt(textField.getText()));
			textArea.append(str);
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 23));
		btnNewButton.setBounds(212, 273, 226, 62);
		contentPane.add(btnNewButton);
		
		textArea = new JTextArea();
		textArea.setBounds(80, 198, 452, 35);
		contentPane.add(textArea);

	}

}
