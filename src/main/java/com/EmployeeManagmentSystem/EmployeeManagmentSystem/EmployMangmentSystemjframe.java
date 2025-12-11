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

public class EmployMangmentSystemjframe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EmployMangmentSystemjframe frame = new EmployMangmentSystemjframe();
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
	public EmployMangmentSystemjframe() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 672, 459);
		contentPane = new JPanel();
		contentPane.setForeground(Color.WHITE);
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel topheadingLabel = new JLabel("WELLCOME TO EWMS");
		topheadingLabel.setForeground(Color.WHITE);
		topheadingLabel.setFont(new Font("Tahoma", Font.BOLD, 30));
		topheadingLabel.setBounds(173, 26, 362, 31);
		contentPane.add(topheadingLabel);
		
		JButton GETEmployeeIDbtn = new JButton("GetEmployeID");
		GETEmployeeIDbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new GETEmployeeIdjfram().setVisible(true);
			}
		});
		GETEmployeeIDbtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		GETEmployeeIDbtn.setBounds(35, 94, 206, 41);
		contentPane.add(GETEmployeeIDbtn);
		
		JButton getallemployeesbtn = new JButton("GETallEmployees");
		getallemployeesbtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new GetAllEmployeesDetaislJFrame().setVisible(true);
			}
		});
		getallemployeesbtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		getallemployeesbtn.setBounds(380, 94, 206, 41);
		contentPane.add(getallemployeesbtn);
		
		JButton AddEmployeebtn = new JButton("ADDEmployee");
		AddEmployeebtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		AddEmployeebtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new AddEmployeejframe().setVisible(true);

			}
		});
		AddEmployeebtn.setBounds(47, 208, 175, 41);
		contentPane.add(AddEmployeebtn);
		
		JButton updateEmployeebtn = new JButton("UpdateEmployee");
		updateEmployeebtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		updateEmployeebtn.setBounds(380, 208, 206, 41);
		contentPane.add(updateEmployeebtn);
		
		JButton deleteemployeebtn = new JButton("DeleteEmpoyee");
		deleteemployeebtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new DeleteEmployee().setVisible(true);
			}
		});
		deleteemployeebtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		deleteemployeebtn.setBounds(227, 322, 197, 41);
		contentPane.add(deleteemployeebtn);

	}
}
