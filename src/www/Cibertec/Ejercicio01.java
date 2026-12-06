package www.Cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JComboBox;

public class Ejercicio01 {

	private JFrame frmMochila;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextField textField;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane_1;
	private JTextArea textArea;
	private JComboBox comboBox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmMochila.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochila = new JFrame();
		frmMochila.setTitle("MOCHILA");
		frmMochila.setBounds(100, 100, 450, 300);
		frmMochila.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochila.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("MODELO");
		lblNewLabel.setBounds(10, 26, 66, 12);
		frmMochila.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("CANTIDAD");
		lblNewLabel_1.setBounds(10, 70, 66, 12);
		frmMochila.getContentPane().add(lblNewLabel_1);
		
		btnNewButton = new JButton("EJECUTAR");
		btnNewButton.setBounds(295, 22, 112, 20);
		frmMochila.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("LIMPIAR");
		btnNewButton_1.setBounds(295, 66, 112, 20);
		frmMochila.getContentPane().add(btnNewButton_1);
		
		textField = new JTextField();
		textField.setBounds(86, 67, 128, 18);
		frmMochila.getContentPane().add(textField);
		textField.setColumns(10);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(355, 37, 1, 1);
		frmMochila.getContentPane().add(scrollPane);
		
		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 116, 416, 137);
		frmMochila.getContentPane().add(scrollPane_1);
		
		textArea = new JTextArea();
		scrollPane_1.setViewportView(textArea);
		
		comboBox = new JComboBox();
		comboBox.setBounds(86, 22, 128, 20);
		frmMochila.getContentPane().add(comboBox);
	}
}
